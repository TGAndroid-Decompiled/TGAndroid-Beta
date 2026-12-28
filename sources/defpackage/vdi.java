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
public abstract class vdi implements se6 {
    public static final boolean d;
    public static final Logger e;
    public static final e9i f;
    public static final Object h;
    public volatile Object a;
    public volatile pdi b;
    public volatile tdi c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        qdi qdiVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(vdi.class.getName());
        try {
            th = null;
            th2 = null;
            qdiVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                qdiVar = new qdi(AtomicReferenceFieldUpdater.newUpdater(tdi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(tdi.class, tdi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, tdi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, pdi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(vdi.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                qdiVar = new Object();
            }
        }
        f = qdiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(vdi vdiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = vdiVar.get();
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

    public static void g(vdi vdiVar) {
        for (tdi b = f.b(vdiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        vdiVar.d();
        pdi a = f.a(vdiVar);
        pdi pdiVar = null;
        while (a != null) {
            pdi pdiVar2 = a.c;
            a.c = pdiVar;
            pdiVar = a;
            a = pdiVar2;
        }
        while (pdiVar != null) {
            Runnable runnable = pdiVar.a;
            pdi pdiVar3 = pdiVar.c;
            runnable.getClass();
            Executor executor = pdiVar.b;
            executor.getClass();
            h(runnable, executor);
            pdiVar = pdiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ss6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof ndi)) {
            if (!(obj instanceof odi)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((odi) obj).a);
        }
        RuntimeException runtimeException = ((ndi) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return vs8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        pdi pdiVar;
        pdi pdiVar2 = pdi.d;
        if (executor != null) {
            if (!isDone() && (pdiVar = this.b) != pdiVar2) {
                pdi pdiVar3 = new pdi(runnable, executor);
                do {
                    pdiVar3.c = pdiVar;
                    if (f.e(this, pdiVar, pdiVar3)) {
                        return;
                    }
                    pdiVar = this.b;
                } while (pdiVar != pdiVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        i1g.h("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        ndi ndiVar;
        ndi ndiVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                ndiVar2 = new ndi(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    ndiVar = ndi.c;
                } else {
                    ndiVar = ndi.d;
                }
                ndiVar2 = ndiVar;
                ndiVar2.getClass();
            }
            if (f.f(this, obj, ndiVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vdi.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(tdi tdiVar) {
        tdiVar.a = null;
        while (true) {
            tdi tdiVar2 = this.c;
            if (tdiVar2 != tdi.c) {
                tdi tdiVar3 = null;
                while (tdiVar2 != null) {
                    tdi tdiVar4 = tdiVar2.b;
                    if (tdiVar2.a != null) {
                        tdiVar3 = tdiVar2;
                    } else if (tdiVar3 != null) {
                        tdiVar3.b = tdiVar4;
                        if (tdiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, tdiVar2, tdiVar4)) {
                    }
                    tdiVar2 = tdiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof ndi;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vdi.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        tdi tdiVar = tdi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            tdi tdiVar2 = this.c;
            if (tdiVar2 != tdiVar) {
                tdi tdiVar3 = new tdi();
                do {
                    e9i e9iVar = f;
                    e9iVar.c(tdiVar3, tdiVar2);
                    if (e9iVar.g(this, tdiVar2, tdiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(tdiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    tdiVar2 = this.c;
                } while (tdiVar2 != tdiVar);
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
