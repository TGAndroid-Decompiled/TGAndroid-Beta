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
public abstract class prf implements qe6 {
    public static final boolean d;
    public static final Logger e;
    public static final nkf f;
    public static final Object h;
    public volatile Object a;
    public volatile jrf b;
    public volatile nrf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        krf krfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(prf.class.getName());
        try {
            th = null;
            th2 = null;
            krfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                krfVar = new krf(AtomicReferenceFieldUpdater.newUpdater(nrf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, nrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(prf.class, nrf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(prf.class, jrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(prf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                krfVar = new Object();
            }
        }
        f = krfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(prf prfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = prfVar.get();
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

    public static void g(prf prfVar) {
        for (nrf b = f.b(prfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        prfVar.d();
        jrf a = f.a(prfVar);
        jrf jrfVar = null;
        while (a != null) {
            jrf jrfVar2 = a.c;
            a.c = jrfVar;
            jrfVar = a;
            a = jrfVar2;
        }
        while (jrfVar != null) {
            Runnable runnable = jrfVar.a;
            jrf jrfVar3 = jrfVar.c;
            runnable.getClass();
            Executor executor = jrfVar.b;
            executor.getClass();
            h(runnable, executor);
            jrfVar = jrfVar3;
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
        if (!(obj instanceof hrf)) {
            if (!(obj instanceof irf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((irf) obj).a);
        }
        RuntimeException runtimeException = ((hrf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return ft8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.d;
        if (!isDone() && (jrfVar = this.b) != jrfVar2) {
            jrf jrfVar3 = new jrf(runnable, executor);
            do {
                jrfVar3.c = jrfVar;
                if (f.e(this, jrfVar, jrfVar3)) {
                    return;
                }
                jrfVar = this.b;
            } while (jrfVar != jrfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        hrf hrfVar;
        hrf hrfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                hrfVar2 = new hrf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    hrfVar = hrf.c;
                } else {
                    hrfVar = hrf.d;
                }
                hrfVar2 = hrfVar;
                hrfVar2.getClass();
            }
            if (f.f(this, obj, hrfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(nrf nrfVar) {
        nrfVar.a = null;
        while (true) {
            nrf nrfVar2 = this.c;
            if (nrfVar2 != nrf.c) {
                nrf nrfVar3 = null;
                while (nrfVar2 != null) {
                    nrf nrfVar4 = nrfVar2.b;
                    if (nrfVar2.a != null) {
                        nrfVar3 = nrfVar2;
                    } else if (nrfVar3 != null) {
                        nrfVar3.b = nrfVar4;
                        if (nrfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, nrfVar2, nrfVar4)) {
                    }
                    nrfVar2 = nrfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof hrf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        nrf nrfVar = nrf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            nrf nrfVar2 = this.c;
            if (nrfVar2 != nrfVar) {
                nrf nrfVar3 = new nrf();
                do {
                    nkf nkfVar = f;
                    nkfVar.c(nrfVar3, nrfVar2);
                    if (nkfVar.g(this, nrfVar2, nrfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(nrfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    nrfVar2 = this.c;
                } while (nrfVar2 != nrfVar);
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
