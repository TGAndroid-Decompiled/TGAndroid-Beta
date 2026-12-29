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
public abstract class phi implements we6 {
    public static final boolean d;
    public static final Logger e;
    public static final wci f;
    public static final Object h;
    public volatile Object a;
    public volatile jhi b;
    public volatile nhi c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        khi khiVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(phi.class.getName());
        try {
            th = null;
            th2 = null;
            khiVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                khiVar = new khi(AtomicReferenceFieldUpdater.newUpdater(nhi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(nhi.class, nhi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(phi.class, nhi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(phi.class, jhi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(phi.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                khiVar = new Object();
            }
        }
        f = khiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(phi phiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = phiVar.get();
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

    public static void g(phi phiVar) {
        for (nhi b = f.b(phiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        phiVar.d();
        jhi a = f.a(phiVar);
        jhi jhiVar = null;
        while (a != null) {
            jhi jhiVar2 = a.c;
            a.c = jhiVar;
            jhiVar = a;
            a = jhiVar2;
        }
        while (jhiVar != null) {
            Runnable runnable = jhiVar.a;
            jhi jhiVar3 = jhiVar.c;
            runnable.getClass();
            Executor executor = jhiVar.b;
            executor.getClass();
            h(runnable, executor);
            jhiVar = jhiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof hhi)) {
            if (!(obj instanceof ihi)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((ihi) obj).a);
        }
        RuntimeException runtimeException = ((hhi) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return nu8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        jhi jhiVar;
        jhi jhiVar2 = jhi.d;
        if (executor != null) {
            if (!isDone() && (jhiVar = this.b) != jhiVar2) {
                jhi jhiVar3 = new jhi(runnable, executor);
                do {
                    jhiVar3.c = jhiVar;
                    if (f.e(this, jhiVar, jhiVar3)) {
                        return;
                    }
                    jhiVar = this.b;
                } while (jhiVar != jhiVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        i3g.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        hhi hhiVar;
        hhi hhiVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                hhiVar2 = new hhi(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    hhiVar = hhi.c;
                } else {
                    hhiVar = hhi.d;
                }
                hhiVar2 = hhiVar;
                hhiVar2.getClass();
            }
            if (f.f(this, obj, hhiVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phi.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(nhi nhiVar) {
        nhiVar.a = null;
        while (true) {
            nhi nhiVar2 = this.c;
            if (nhiVar2 != nhi.c) {
                nhi nhiVar3 = null;
                while (nhiVar2 != null) {
                    nhi nhiVar4 = nhiVar2.b;
                    if (nhiVar2.a != null) {
                        nhiVar3 = nhiVar2;
                    } else if (nhiVar3 != null) {
                        nhiVar3.b = nhiVar4;
                        if (nhiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, nhiVar2, nhiVar4)) {
                    }
                    nhiVar2 = nhiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof hhi;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.phi.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        nhi nhiVar = nhi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            nhi nhiVar2 = this.c;
            if (nhiVar2 != nhiVar) {
                nhi nhiVar3 = new nhi();
                do {
                    wci wciVar = f;
                    wciVar.c(nhiVar3, nhiVar2);
                    if (wciVar.g(this, nhiVar2, nhiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(nhiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    nhiVar2 = this.c;
                } while (nhiVar2 != nhiVar);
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
