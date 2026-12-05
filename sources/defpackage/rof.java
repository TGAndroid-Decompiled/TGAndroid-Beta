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
public abstract class rof implements gc6 {
    public static final boolean d;
    public static final Logger e;
    public static final lhf f;
    public static final Object h;
    public volatile Object a;
    public volatile lof b;
    public volatile pof c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        mof mofVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(rof.class.getName());
        try {
            th = null;
            th2 = null;
            mofVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                mofVar = new mof(AtomicReferenceFieldUpdater.newUpdater(pof.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(pof.class, pof.class, "b"), AtomicReferenceFieldUpdater.newUpdater(rof.class, pof.class, "c"), AtomicReferenceFieldUpdater.newUpdater(rof.class, lof.class, "b"), AtomicReferenceFieldUpdater.newUpdater(rof.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                mofVar = new Object();
            }
        }
        f = mofVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(rof rofVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = rofVar.get();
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

    public static void g(rof rofVar) {
        for (pof b = f.b(rofVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        rofVar.d();
        lof a = f.a(rofVar);
        lof lofVar = null;
        while (a != null) {
            lof lofVar2 = a.c;
            a.c = lofVar;
            lofVar = a;
            a = lofVar2;
        }
        while (lofVar != null) {
            Runnable runnable = lofVar.a;
            lof lofVar3 = lofVar.c;
            runnable.getClass();
            Executor executor = lofVar.b;
            executor.getClass();
            h(runnable, executor);
            lofVar = lofVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", tg4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof jof)) {
            if (!(obj instanceof kof)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((kof) obj).a);
        }
        RuntimeException runtimeException = ((jof) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return xq8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        lof lofVar;
        lof lofVar2 = lof.d;
        if (!isDone() && (lofVar = this.b) != lofVar2) {
            lof lofVar3 = new lof(runnable, executor);
            do {
                lofVar3.c = lofVar;
                if (f.e(this, lofVar, lofVar3)) {
                    return;
                }
                lofVar = this.b;
            } while (lofVar != lofVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        jof jofVar;
        jof jofVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                jofVar2 = new jof(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    jofVar = jof.c;
                } else {
                    jofVar = jof.d;
                }
                jofVar2 = jofVar;
                jofVar2.getClass();
            }
            if (f.f(this, obj, jofVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rof.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(pof pofVar) {
        pofVar.a = null;
        while (true) {
            pof pofVar2 = this.c;
            if (pofVar2 != pof.c) {
                pof pofVar3 = null;
                while (pofVar2 != null) {
                    pof pofVar4 = pofVar2.b;
                    if (pofVar2.a != null) {
                        pofVar3 = pofVar2;
                    } else if (pofVar3 != null) {
                        pofVar3.b = pofVar4;
                        if (pofVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, pofVar2, pofVar4)) {
                    }
                    pofVar2 = pofVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof jof;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rof.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        pof pofVar = pof.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            pof pofVar2 = this.c;
            if (pofVar2 != pofVar) {
                pof pofVar3 = new pof();
                do {
                    lhf lhfVar = f;
                    lhfVar.c(pofVar3, pofVar2);
                    if (lhfVar.g(this, pofVar2, pofVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(pofVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    pofVar2 = this.c;
                } while (pofVar2 != pofVar);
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
