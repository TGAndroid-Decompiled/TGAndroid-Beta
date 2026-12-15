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
public abstract class lrf implements ne6 {
    public static final boolean d;
    public static final Logger e;
    public static final jkf f;
    public static final Object h;
    public volatile Object a;
    public volatile frf b;
    public volatile jrf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        grf grfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(lrf.class.getName());
        try {
            th = null;
            th2 = null;
            grfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                grfVar = new grf(AtomicReferenceFieldUpdater.newUpdater(jrf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(jrf.class, jrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(lrf.class, jrf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(lrf.class, frf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(lrf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                grfVar = new Object();
            }
        }
        f = grfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(lrf lrfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = lrfVar.get();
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

    public static void g(lrf lrfVar) {
        for (jrf b = f.b(lrfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        lrfVar.d();
        frf a = f.a(lrfVar);
        frf frfVar = null;
        while (a != null) {
            frf frfVar2 = a.c;
            a.c = frfVar;
            frfVar = a;
            a = frfVar2;
        }
        while (frfVar != null) {
            Runnable runnable = frfVar.a;
            frf frfVar3 = frfVar.c;
            runnable.getClass();
            Executor executor = frfVar.b;
            executor.getClass();
            h(runnable, executor);
            frfVar = frfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", io4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof drf)) {
            if (!(obj instanceof erf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((erf) obj).a);
        }
        RuntimeException runtimeException = ((drf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return ct8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        frf frfVar;
        frf frfVar2 = frf.d;
        if (!isDone() && (frfVar = this.b) != frfVar2) {
            frf frfVar3 = new frf(runnable, executor);
            do {
                frfVar3.c = frfVar;
                if (f.e(this, frfVar, frfVar3)) {
                    return;
                }
                frfVar = this.b;
            } while (frfVar != frfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        drf drfVar;
        drf drfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                drfVar2 = new drf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    drfVar = drf.c;
                } else {
                    drfVar = drf.d;
                }
                drfVar2 = drfVar;
                drfVar2.getClass();
            }
            if (f.f(this, obj, drfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lrf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(jrf jrfVar) {
        jrfVar.a = null;
        while (true) {
            jrf jrfVar2 = this.c;
            if (jrfVar2 != jrf.c) {
                jrf jrfVar3 = null;
                while (jrfVar2 != null) {
                    jrf jrfVar4 = jrfVar2.b;
                    if (jrfVar2.a != null) {
                        jrfVar3 = jrfVar2;
                    } else if (jrfVar3 != null) {
                        jrfVar3.b = jrfVar4;
                        if (jrfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, jrfVar2, jrfVar4)) {
                    }
                    jrfVar2 = jrfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof drf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lrf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        jrf jrfVar = jrf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            jrf jrfVar2 = this.c;
            if (jrfVar2 != jrfVar) {
                jrf jrfVar3 = new jrf();
                do {
                    jkf jkfVar = f;
                    jkfVar.c(jrfVar3, jrfVar2);
                    if (jkfVar.g(this, jrfVar2, jrfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(jrfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    jrfVar2 = this.c;
                } while (jrfVar2 != jrfVar);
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
