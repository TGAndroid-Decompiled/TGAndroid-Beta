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
public abstract class nnh implements xk6 {
    public static final boolean d;
    public static final Logger e;
    public static final jih f;
    public static final Object h;
    public volatile Object a;
    public volatile hnh b;
    public volatile lnh c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        inh inhVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(nnh.class.getName());
        try {
            th = null;
            th2 = null;
            inhVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                inhVar = new inh(AtomicReferenceFieldUpdater.newUpdater(lnh.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lnh.class, lnh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, lnh.class, "c"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, hnh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                inhVar = new Object();
            }
        }
        f = inhVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(nnh nnhVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = nnhVar.get();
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

    public static void g(nnh nnhVar) {
        for (lnh b = f.b(nnhVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        nnhVar.d();
        hnh a = f.a(nnhVar);
        hnh hnhVar = null;
        while (a != null) {
            hnh hnhVar2 = a.c;
            a.c = hnhVar;
            hnhVar = a;
            a = hnhVar2;
        }
        while (hnhVar != null) {
            Runnable runnable = hnhVar.a;
            hnh hnhVar3 = hnhVar.c;
            runnable.getClass();
            Executor executor = hnhVar.b;
            executor.getClass();
            h(runnable, executor);
            hnhVar = hnhVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof fnh)) {
            if (!(obj instanceof gnh)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((gnh) obj).a);
        }
        RuntimeException runtimeException = ((fnh) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return g19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        hnh hnhVar;
        hnh hnhVar2 = hnh.d;
        if (executor != null) {
            if (!isDone() && (hnhVar = this.b) != hnhVar2) {
                hnh hnhVar3 = new hnh(runnable, executor);
                do {
                    hnhVar3.c = hnhVar;
                    if (f.e(this, hnhVar, hnhVar3)) {
                        return;
                    }
                    hnhVar = this.b;
                } while (hnhVar != hnhVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        yaf.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        fnh fnhVar;
        fnh fnhVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                fnhVar2 = new fnh(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    fnhVar = fnh.c;
                } else {
                    fnhVar = fnh.d;
                }
                fnhVar2 = fnhVar;
                fnhVar2.getClass();
            }
            if (f.f(this, obj, fnhVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nnh.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(lnh lnhVar) {
        lnhVar.a = null;
        while (true) {
            lnh lnhVar2 = this.c;
            if (lnhVar2 != lnh.c) {
                lnh lnhVar3 = null;
                while (lnhVar2 != null) {
                    lnh lnhVar4 = lnhVar2.b;
                    if (lnhVar2.a != null) {
                        lnhVar3 = lnhVar2;
                    } else if (lnhVar3 != null) {
                        lnhVar3.b = lnhVar4;
                        if (lnhVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, lnhVar2, lnhVar4)) {
                    }
                    lnhVar2 = lnhVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof fnh;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nnh.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        lnh lnhVar = lnh.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            lnh lnhVar2 = this.c;
            if (lnhVar2 != lnhVar) {
                lnh lnhVar3 = new lnh();
                do {
                    jih jihVar = f;
                    jihVar.c(lnhVar3, lnhVar2);
                    if (jihVar.g(this, lnhVar2, lnhVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(lnhVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    lnhVar2 = this.c;
                } while (lnhVar2 != lnhVar);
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
