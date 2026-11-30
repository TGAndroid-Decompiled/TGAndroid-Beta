package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class alf implements da6 {
    public static final boolean d;
    public static final Logger e;
    public static final odf f;
    public static final Object h;
    public volatile Object a;
    public volatile ukf b;
    public volatile ykf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        vkf vkfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(alf.class.getName());
        try {
            th = null;
            th2 = null;
            vkfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                vkfVar = new vkf(AtomicReferenceFieldUpdater.newUpdater(ykf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(ykf.class, ykf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(alf.class, ykf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(alf.class, ukf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(alf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                vkfVar = new Object();
            }
        }
        f = vkfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(alf alfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = alfVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(alf alfVar) {
        for (ykf b = f.b(alfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        alfVar.d();
        ukf a = f.a(alfVar);
        ukf ukfVar = null;
        while (a != null) {
            ukf ukfVar2 = a.c;
            a.c = ukfVar;
            ukfVar = a;
            a = ukfVar2;
        }
        while (ukfVar != null) {
            Runnable runnable = ukfVar.a;
            ukf ukfVar3 = ukfVar.c;
            runnable.getClass();
            Executor executor = ukfVar.b;
            executor.getClass();
            h(runnable, executor);
            ukfVar = ukfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", se4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof skf)) {
            if (!(obj instanceof tkf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((tkf) obj).a);
        }
        RuntimeException runtimeException = ((skf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return tn8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        ukf ukfVar;
        ukf ukfVar2 = ukf.d;
        if (!isDone() && (ukfVar = this.b) != ukfVar2) {
            ukf ukfVar3 = new ukf(runnable, executor);
            do {
                ukfVar3.c = ukfVar;
                if (f.e(this, ukfVar, ukfVar3)) {
                    return;
                }
                ukfVar = this.b;
            } while (ukfVar != ukfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        skf skfVar;
        skf skfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                skfVar2 = new skf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    skfVar = skf.c;
                } else {
                    skfVar = skf.d;
                }
                skfVar2 = skfVar;
                skfVar2.getClass();
            }
            if (f.f(this, obj, skfVar2)) {
                g(this);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override
    public final java.lang.Object get(long r18, java.util.concurrent.TimeUnit r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.alf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(ykf ykfVar) {
        ykfVar.a = null;
        while (true) {
            ykf ykfVar2 = this.c;
            if (ykfVar2 != ykf.c) {
                ykf ykfVar3 = null;
                while (ykfVar2 != null) {
                    ykf ykfVar4 = ykfVar2.b;
                    if (ykfVar2.a != null) {
                        ykfVar3 = ykfVar2;
                    } else if (ykfVar3 != null) {
                        ykfVar3.b = ykfVar4;
                        if (ykfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, ykfVar2, ykfVar4)) {
                    }
                    ykfVar2 = ykfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof skf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.alf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        ykf ykfVar = ykf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            ykf ykfVar2 = this.c;
            if (ykfVar2 != ykfVar) {
                ykf ykfVar3 = new ykf();
                do {
                    odf odfVar = f;
                    odfVar.c(ykfVar3, ykfVar2);
                    if (odfVar.g(this, ykfVar2, ykfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(ykfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    ykfVar2 = this.c;
                } while (ykfVar2 != ykfVar);
                Object obj3 = this.a;
                obj3.getClass();
                return j(obj3);
            }
            Object obj32 = this.a;
            obj32.getClass();
            return j(obj32);
        }
        throw new InterruptedException();
    }
}
