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
public abstract class cmf implements bb6 {
    public static final boolean d;
    public static final Logger e;
    public static final sef f;
    public static final Object h;
    public volatile Object a;
    public volatile wlf b;
    public volatile amf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        xlf xlfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(cmf.class.getName());
        try {
            th = null;
            th2 = null;
            xlfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                xlfVar = new xlf(AtomicReferenceFieldUpdater.newUpdater(amf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(amf.class, amf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(cmf.class, amf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(cmf.class, wlf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(cmf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                xlfVar = new Object();
            }
        }
        f = xlfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(cmf cmfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = cmfVar.get();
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

    public static void g(cmf cmfVar) {
        for (amf b = f.b(cmfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        cmfVar.d();
        wlf a = f.a(cmfVar);
        wlf wlfVar = null;
        while (a != null) {
            wlf wlfVar2 = a.c;
            a.c = wlfVar;
            wlfVar = a;
            a = wlfVar2;
        }
        while (wlfVar != null) {
            Runnable runnable = wlfVar.a;
            wlf wlfVar3 = wlfVar.c;
            runnable.getClass();
            Executor executor = wlfVar.b;
            executor.getClass();
            h(runnable, executor);
            wlfVar = wlfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", of4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof ulf)) {
            if (!(obj instanceof vlf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((vlf) obj).a);
        }
        RuntimeException runtimeException = ((ulf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return yo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        wlf wlfVar;
        wlf wlfVar2 = wlf.d;
        if (!isDone() && (wlfVar = this.b) != wlfVar2) {
            wlf wlfVar3 = new wlf(runnable, executor);
            do {
                wlfVar3.c = wlfVar;
                if (f.e(this, wlfVar, wlfVar3)) {
                    return;
                }
                wlfVar = this.b;
            } while (wlfVar != wlfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ulf ulfVar;
        ulf ulfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                ulfVar2 = new ulf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    ulfVar = ulf.c;
                } else {
                    ulfVar = ulf.d;
                }
                ulfVar2 = ulfVar;
                ulfVar2.getClass();
            }
            if (f.f(this, obj, ulfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(amf amfVar) {
        amfVar.a = null;
        while (true) {
            amf amfVar2 = this.c;
            if (amfVar2 != amf.c) {
                amf amfVar3 = null;
                while (amfVar2 != null) {
                    amf amfVar4 = amfVar2.b;
                    if (amfVar2.a != null) {
                        amfVar3 = amfVar2;
                    } else if (amfVar3 != null) {
                        amfVar3.b = amfVar4;
                        if (amfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, amfVar2, amfVar4)) {
                    }
                    amfVar2 = amfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof ulf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        amf amfVar = amf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            amf amfVar2 = this.c;
            if (amfVar2 != amfVar) {
                amf amfVar3 = new amf();
                do {
                    sef sefVar = f;
                    sefVar.c(amfVar3, amfVar2);
                    if (sefVar.g(this, amfVar2, amfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(amfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    amfVar2 = this.c;
                } while (amfVar2 != amfVar);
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
