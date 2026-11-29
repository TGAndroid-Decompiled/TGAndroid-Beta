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
public abstract class ujf implements v96 {
    public static final boolean d;
    public static final Logger e;
    public static final gcf f;
    public static final Object h;
    public volatile Object a;
    public volatile ojf b;
    public volatile sjf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        pjf pjfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ujf.class.getName());
        try {
            th = null;
            th2 = null;
            pjfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                pjfVar = new pjf(AtomicReferenceFieldUpdater.newUpdater(sjf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(sjf.class, sjf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, sjf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, ojf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                pjfVar = new Object();
            }
        }
        f = pjfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ujf ujfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ujfVar.get();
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

    public static void g(ujf ujfVar) {
        for (sjf b = f.b(ujfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ujfVar.d();
        ojf a = f.a(ujfVar);
        ojf ojfVar = null;
        while (a != null) {
            ojf ojfVar2 = a.c;
            a.c = ojfVar;
            ojfVar = a;
            a = ojfVar2;
        }
        while (ojfVar != null) {
            Runnable runnable = ojfVar.a;
            ojf ojfVar3 = ojfVar.c;
            runnable.getClass();
            Executor executor = ojfVar.b;
            executor.getClass();
            h(runnable, executor);
            ojfVar = ojfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof mjf)) {
            if (!(obj instanceof njf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((njf) obj).a);
        }
        RuntimeException runtimeException = ((mjf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return um8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        ojf ojfVar;
        ojf ojfVar2 = ojf.d;
        if (!isDone() && (ojfVar = this.b) != ojfVar2) {
            ojf ojfVar3 = new ojf(runnable, executor);
            do {
                ojfVar3.c = ojfVar;
                if (f.e(this, ojfVar, ojfVar3)) {
                    return;
                }
                ojfVar = this.b;
            } while (ojfVar != ojfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        mjf mjfVar;
        mjf mjfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                mjfVar2 = new mjf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    mjfVar = mjf.c;
                } else {
                    mjfVar = mjf.d;
                }
                mjfVar2 = mjfVar;
                mjfVar2.getClass();
            }
            if (f.f(this, obj, mjfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(sjf sjfVar) {
        sjfVar.a = null;
        while (true) {
            sjf sjfVar2 = this.c;
            if (sjfVar2 != sjf.c) {
                sjf sjfVar3 = null;
                while (sjfVar2 != null) {
                    sjf sjfVar4 = sjfVar2.b;
                    if (sjfVar2.a != null) {
                        sjfVar3 = sjfVar2;
                    } else if (sjfVar3 != null) {
                        sjfVar3.b = sjfVar4;
                        if (sjfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, sjfVar2, sjfVar4)) {
                    }
                    sjfVar2 = sjfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof mjf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        sjf sjfVar = sjf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            sjf sjfVar2 = this.c;
            if (sjfVar2 != sjfVar) {
                sjf sjfVar3 = new sjf();
                do {
                    gcf gcfVar = f;
                    gcfVar.c(sjfVar3, sjfVar2);
                    if (gcfVar.g(this, sjfVar2, sjfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(sjfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    sjfVar2 = this.c;
                } while (sjfVar2 != sjfVar);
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
