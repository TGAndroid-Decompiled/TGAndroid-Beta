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
public abstract class dmf implements bb6 {
    public static final boolean d;
    public static final Logger e;
    public static final tef f;
    public static final Object h;
    public volatile Object a;
    public volatile xlf b;
    public volatile bmf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        ylf ylfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(dmf.class.getName());
        try {
            th = null;
            th2 = null;
            ylfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                ylfVar = new ylf(AtomicReferenceFieldUpdater.newUpdater(bmf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bmf.class, bmf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, bmf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, xlf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                ylfVar = new Object();
            }
        }
        f = ylfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(dmf dmfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = dmfVar.get();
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

    public static void g(dmf dmfVar) {
        for (bmf b = f.b(dmfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        dmfVar.d();
        xlf a = f.a(dmfVar);
        xlf xlfVar = null;
        while (a != null) {
            xlf xlfVar2 = a.c;
            a.c = xlfVar;
            xlfVar = a;
            a = xlfVar2;
        }
        while (xlfVar != null) {
            Runnable runnable = xlfVar.a;
            xlf xlfVar3 = xlfVar.c;
            runnable.getClass();
            Executor executor = xlfVar.b;
            executor.getClass();
            h(runnable, executor);
            xlfVar = xlfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof vlf)) {
            if (!(obj instanceof wlf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((wlf) obj).a);
        }
        RuntimeException runtimeException = ((vlf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return zo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.d;
        if (!isDone() && (xlfVar = this.b) != xlfVar2) {
            xlf xlfVar3 = new xlf(runnable, executor);
            do {
                xlfVar3.c = xlfVar;
                if (f.e(this, xlfVar, xlfVar3)) {
                    return;
                }
                xlfVar = this.b;
            } while (xlfVar != xlfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        vlf vlfVar;
        vlf vlfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                vlfVar2 = new vlf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    vlfVar = vlf.c;
                } else {
                    vlfVar = vlf.d;
                }
                vlfVar2 = vlfVar;
                vlfVar2.getClass();
            }
            if (f.f(this, obj, vlfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dmf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(bmf bmfVar) {
        bmfVar.a = null;
        while (true) {
            bmf bmfVar2 = this.c;
            if (bmfVar2 != bmf.c) {
                bmf bmfVar3 = null;
                while (bmfVar2 != null) {
                    bmf bmfVar4 = bmfVar2.b;
                    if (bmfVar2.a != null) {
                        bmfVar3 = bmfVar2;
                    } else if (bmfVar3 != null) {
                        bmfVar3.b = bmfVar4;
                        if (bmfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, bmfVar2, bmfVar4)) {
                    }
                    bmfVar2 = bmfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof vlf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dmf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        bmf bmfVar = bmf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            bmf bmfVar2 = this.c;
            if (bmfVar2 != bmfVar) {
                bmf bmfVar3 = new bmf();
                do {
                    tef tefVar = f;
                    tefVar.c(bmfVar3, bmfVar2);
                    if (tefVar.g(this, bmfVar2, bmfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(bmfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    bmfVar2 = this.c;
                } while (bmfVar2 != bmfVar);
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
