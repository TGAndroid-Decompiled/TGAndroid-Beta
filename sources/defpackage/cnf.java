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
public abstract class cnf implements ub6 {
    public static final boolean d;
    public static final Logger e;
    public static final sff f;
    public static final Object h;
    public volatile Object a;
    public volatile wmf b;
    public volatile anf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        xmf xmfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(cnf.class.getName());
        try {
            th = null;
            th2 = null;
            xmfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                xmfVar = new xmf(AtomicReferenceFieldUpdater.newUpdater(anf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(anf.class, anf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(cnf.class, anf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(cnf.class, wmf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(cnf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                xmfVar = new Object();
            }
        }
        f = xmfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(cnf cnfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = cnfVar.get();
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

    public static void g(cnf cnfVar) {
        for (anf b = f.b(cnfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        cnfVar.d();
        wmf a = f.a(cnfVar);
        wmf wmfVar = null;
        while (a != null) {
            wmf wmfVar2 = a.c;
            a.c = wmfVar;
            wmfVar = a;
            a = wmfVar2;
        }
        while (wmfVar != null) {
            Runnable runnable = wmfVar.a;
            wmf wmfVar3 = wmfVar.c;
            runnable.getClass();
            Executor executor = wmfVar.b;
            executor.getClass();
            h(runnable, executor);
            wmfVar = wmfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ig4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof umf)) {
            if (!(obj instanceof vmf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((vmf) obj).a);
        }
        RuntimeException runtimeException = ((umf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return np8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        wmf wmfVar;
        wmf wmfVar2 = wmf.d;
        if (!isDone() && (wmfVar = this.b) != wmfVar2) {
            wmf wmfVar3 = new wmf(runnable, executor);
            do {
                wmfVar3.c = wmfVar;
                if (f.e(this, wmfVar, wmfVar3)) {
                    return;
                }
                wmfVar = this.b;
            } while (wmfVar != wmfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        umf umfVar;
        umf umfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                umfVar2 = new umf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    umfVar = umf.c;
                } else {
                    umfVar = umf.d;
                }
                umfVar2 = umfVar;
                umfVar2.getClass();
            }
            if (f.f(this, obj, umfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cnf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(anf anfVar) {
        anfVar.a = null;
        while (true) {
            anf anfVar2 = this.c;
            if (anfVar2 != anf.c) {
                anf anfVar3 = null;
                while (anfVar2 != null) {
                    anf anfVar4 = anfVar2.b;
                    if (anfVar2.a != null) {
                        anfVar3 = anfVar2;
                    } else if (anfVar3 != null) {
                        anfVar3.b = anfVar4;
                        if (anfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, anfVar2, anfVar4)) {
                    }
                    anfVar2 = anfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof umf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cnf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        anf anfVar = anf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            anf anfVar2 = this.c;
            if (anfVar2 != anfVar) {
                anf anfVar3 = new anf();
                do {
                    sff sffVar = f;
                    sffVar.c(anfVar3, anfVar2);
                    if (sffVar.g(this, anfVar2, anfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(anfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    anfVar2 = this.c;
                } while (anfVar2 != anfVar);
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
