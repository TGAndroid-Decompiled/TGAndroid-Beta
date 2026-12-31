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
public abstract class api implements ib6 {
    public static final boolean d;
    public static final Logger e;
    public static final cmi f;
    public static final Object h;
    public volatile Object a;
    public volatile uoi b;
    public volatile yoi c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        voi voiVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(api.class.getName());
        try {
            th = null;
            th2 = null;
            voiVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                voiVar = new voi(AtomicReferenceFieldUpdater.newUpdater(yoi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(yoi.class, yoi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(api.class, yoi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(api.class, uoi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(api.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                voiVar = new Object();
            }
        }
        f = voiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(api apiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = apiVar.get();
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

    public static void g(api apiVar) {
        for (yoi b = f.b(apiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        apiVar.d();
        uoi a = f.a(apiVar);
        uoi uoiVar = null;
        while (a != null) {
            uoi uoiVar2 = a.c;
            a.c = uoiVar;
            uoiVar = a;
            a = uoiVar2;
        }
        while (uoiVar != null) {
            Runnable runnable = uoiVar.a;
            uoi uoiVar3 = uoiVar.c;
            runnable.getClass();
            Executor executor = uoiVar.b;
            executor.getClass();
            h(runnable, executor);
            uoiVar = uoiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zo6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof soi)) {
            if (!(obj instanceof toi)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((toi) obj).a);
        }
        RuntimeException runtimeException = ((soi) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return qp8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        uoi uoiVar;
        uoi uoiVar2 = uoi.d;
        if (executor != null) {
            if (!isDone() && (uoiVar = this.b) != uoiVar2) {
                uoi uoiVar3 = new uoi(runnable, executor);
                do {
                    uoiVar3.c = uoiVar;
                    if (f.e(this, uoiVar, uoiVar3)) {
                        return;
                    }
                    uoiVar = this.b;
                } while (uoiVar != uoiVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        scg.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        soi soiVar;
        soi soiVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                soiVar2 = new soi(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    soiVar = soi.c;
                } else {
                    soiVar = soi.d;
                }
                soiVar2 = soiVar;
                soiVar2.getClass();
            }
            if (f.f(this, obj, soiVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.api.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(yoi yoiVar) {
        yoiVar.a = null;
        while (true) {
            yoi yoiVar2 = this.c;
            if (yoiVar2 != yoi.c) {
                yoi yoiVar3 = null;
                while (yoiVar2 != null) {
                    yoi yoiVar4 = yoiVar2.b;
                    if (yoiVar2.a != null) {
                        yoiVar3 = yoiVar2;
                    } else if (yoiVar3 != null) {
                        yoiVar3.b = yoiVar4;
                        if (yoiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, yoiVar2, yoiVar4)) {
                    }
                    yoiVar2 = yoiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof soi;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.api.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        yoi yoiVar = yoi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            yoi yoiVar2 = this.c;
            if (yoiVar2 != yoiVar) {
                yoi yoiVar3 = new yoi();
                do {
                    cmi cmiVar = f;
                    cmiVar.c(yoiVar3, yoiVar2);
                    if (cmiVar.g(this, yoiVar2, yoiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(yoiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    yoiVar2 = this.c;
                } while (yoiVar2 != yoiVar);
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
