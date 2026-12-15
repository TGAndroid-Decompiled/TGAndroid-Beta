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
public abstract class brf implements le6 {
    public static final boolean d;
    public static final Logger e;
    public static final zjf f;
    public static final Object h;
    public volatile Object a;
    public volatile vqf b;
    public volatile zqf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        wqf wqfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(brf.class.getName());
        try {
            th = null;
            th2 = null;
            wqfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                wqfVar = new wqf(AtomicReferenceFieldUpdater.newUpdater(zqf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(zqf.class, zqf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(brf.class, zqf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(brf.class, vqf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(brf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                wqfVar = new Object();
            }
        }
        f = wqfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(brf brfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = brfVar.get();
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

    public static void g(brf brfVar) {
        for (zqf b = f.b(brfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        brfVar.d();
        vqf a = f.a(brfVar);
        vqf vqfVar = null;
        while (a != null) {
            vqf vqfVar2 = a.c;
            a.c = vqfVar;
            vqfVar = a;
            a = vqfVar2;
        }
        while (vqfVar != null) {
            Runnable runnable = vqfVar.a;
            vqf vqfVar3 = vqfVar.c;
            runnable.getClass();
            Executor executor = vqfVar.b;
            executor.getClass();
            h(runnable, executor);
            vqfVar = vqfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", go4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof tqf)) {
            if (!(obj instanceof uqf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((uqf) obj).a);
        }
        RuntimeException runtimeException = ((tqf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return zs8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        vqf vqfVar;
        vqf vqfVar2 = vqf.d;
        if (!isDone() && (vqfVar = this.b) != vqfVar2) {
            vqf vqfVar3 = new vqf(runnable, executor);
            do {
                vqfVar3.c = vqfVar;
                if (f.e(this, vqfVar, vqfVar3)) {
                    return;
                }
                vqfVar = this.b;
            } while (vqfVar != vqfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        tqf tqfVar;
        tqf tqfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                tqfVar2 = new tqf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    tqfVar = tqf.c;
                } else {
                    tqfVar = tqf.d;
                }
                tqfVar2 = tqfVar;
                tqfVar2.getClass();
            }
            if (f.f(this, obj, tqfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.brf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(zqf zqfVar) {
        zqfVar.a = null;
        while (true) {
            zqf zqfVar2 = this.c;
            if (zqfVar2 != zqf.c) {
                zqf zqfVar3 = null;
                while (zqfVar2 != null) {
                    zqf zqfVar4 = zqfVar2.b;
                    if (zqfVar2.a != null) {
                        zqfVar3 = zqfVar2;
                    } else if (zqfVar3 != null) {
                        zqfVar3.b = zqfVar4;
                        if (zqfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, zqfVar2, zqfVar4)) {
                    }
                    zqfVar2 = zqfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof tqf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.brf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        zqf zqfVar = zqf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            zqf zqfVar2 = this.c;
            if (zqfVar2 != zqfVar) {
                zqf zqfVar3 = new zqf();
                do {
                    zjf zjfVar = f;
                    zjfVar.c(zqfVar3, zqfVar2);
                    if (zjfVar.g(this, zqfVar2, zqfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(zqfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    zqfVar2 = this.c;
                } while (zqfVar2 != zqfVar);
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
