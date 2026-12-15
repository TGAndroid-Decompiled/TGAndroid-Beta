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
public abstract class nrf implements oe6 {
    public static final boolean d;
    public static final Logger e;
    public static final lkf f;
    public static final Object h;
    public volatile Object a;
    public volatile hrf b;
    public volatile lrf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        irf irfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(nrf.class.getName());
        try {
            th = null;
            th2 = null;
            irfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                irfVar = new irf(AtomicReferenceFieldUpdater.newUpdater(lrf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lrf.class, lrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, lrf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, hrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                irfVar = new Object();
            }
        }
        f = irfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(nrf nrfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = nrfVar.get();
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

    public static void g(nrf nrfVar) {
        for (lrf b = f.b(nrfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        nrfVar.d();
        hrf a = f.a(nrfVar);
        hrf hrfVar = null;
        while (a != null) {
            hrf hrfVar2 = a.c;
            a.c = hrfVar;
            hrfVar = a;
            a = hrfVar2;
        }
        while (hrfVar != null) {
            Runnable runnable = hrfVar.a;
            hrf hrfVar3 = hrfVar.c;
            runnable.getClass();
            Executor executor = hrfVar.b;
            executor.getClass();
            h(runnable, executor);
            hrfVar = hrfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof frf)) {
            if (!(obj instanceof grf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((grf) obj).a);
        }
        RuntimeException runtimeException = ((frf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return dt8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        hrf hrfVar;
        hrf hrfVar2 = hrf.d;
        if (!isDone() && (hrfVar = this.b) != hrfVar2) {
            hrf hrfVar3 = new hrf(runnable, executor);
            do {
                hrfVar3.c = hrfVar;
                if (f.e(this, hrfVar, hrfVar3)) {
                    return;
                }
                hrfVar = this.b;
            } while (hrfVar != hrfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        frf frfVar;
        frf frfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                frfVar2 = new frf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    frfVar = frf.c;
                } else {
                    frfVar = frf.d;
                }
                frfVar2 = frfVar;
                frfVar2.getClass();
            }
            if (f.f(this, obj, frfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nrf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(lrf lrfVar) {
        lrfVar.a = null;
        while (true) {
            lrf lrfVar2 = this.c;
            if (lrfVar2 != lrf.c) {
                lrf lrfVar3 = null;
                while (lrfVar2 != null) {
                    lrf lrfVar4 = lrfVar2.b;
                    if (lrfVar2.a != null) {
                        lrfVar3 = lrfVar2;
                    } else if (lrfVar3 != null) {
                        lrfVar3.b = lrfVar4;
                        if (lrfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, lrfVar2, lrfVar4)) {
                    }
                    lrfVar2 = lrfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof frf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nrf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        lrf lrfVar = lrf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            lrf lrfVar2 = this.c;
            if (lrfVar2 != lrfVar) {
                lrf lrfVar3 = new lrf();
                do {
                    lkf lkfVar = f;
                    lkfVar.c(lrfVar3, lrfVar2);
                    if (lkfVar.g(this, lrfVar2, lrfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(lrfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    lrfVar2 = this.c;
                } while (lrfVar2 != lrfVar);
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
