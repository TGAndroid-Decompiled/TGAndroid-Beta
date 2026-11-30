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
public abstract class ijf implements a96 {
    public static final boolean d;
    public static final Logger e;
    public static final ubf f;
    public static final Object h;
    public volatile Object a;
    public volatile cjf b;
    public volatile gjf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        djf djfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ijf.class.getName());
        try {
            th = null;
            th2 = null;
            djfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                djfVar = new djf(AtomicReferenceFieldUpdater.newUpdater(gjf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gjf.class, gjf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ijf.class, gjf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ijf.class, cjf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ijf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                djfVar = new Object();
            }
        }
        f = djfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ijf ijfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ijfVar.get();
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

    public static void g(ijf ijfVar) {
        for (gjf b = f.b(ijfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ijfVar.d();
        cjf a = f.a(ijfVar);
        cjf cjfVar = null;
        while (a != null) {
            cjf cjfVar2 = a.c;
            a.c = cjfVar;
            cjfVar = a;
            a = cjfVar2;
        }
        while (cjfVar != null) {
            Runnable runnable = cjfVar.a;
            cjf cjfVar3 = cjfVar.c;
            runnable.getClass();
            Executor executor = cjfVar.b;
            executor.getClass();
            h(runnable, executor);
            cjfVar = cjfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", me4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof ajf)) {
            if (!(obj instanceof bjf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((bjf) obj).a);
        }
        RuntimeException runtimeException = ((ajf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return km8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        cjf cjfVar;
        cjf cjfVar2 = cjf.d;
        if (!isDone() && (cjfVar = this.b) != cjfVar2) {
            cjf cjfVar3 = new cjf(runnable, executor);
            do {
                cjfVar3.c = cjfVar;
                if (f.e(this, cjfVar, cjfVar3)) {
                    return;
                }
                cjfVar = this.b;
            } while (cjfVar != cjfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ajf ajfVar;
        ajf ajfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                ajfVar2 = new ajf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    ajfVar = ajf.c;
                } else {
                    ajfVar = ajf.d;
                }
                ajfVar2 = ajfVar;
                ajfVar2.getClass();
            }
            if (f.f(this, obj, ajfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(gjf gjfVar) {
        gjfVar.a = null;
        while (true) {
            gjf gjfVar2 = this.c;
            if (gjfVar2 != gjf.c) {
                gjf gjfVar3 = null;
                while (gjfVar2 != null) {
                    gjf gjfVar4 = gjfVar2.b;
                    if (gjfVar2.a != null) {
                        gjfVar3 = gjfVar2;
                    } else if (gjfVar3 != null) {
                        gjfVar3.b = gjfVar4;
                        if (gjfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, gjfVar2, gjfVar4)) {
                    }
                    gjfVar2 = gjfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof ajf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        gjf gjfVar = gjf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            gjf gjfVar2 = this.c;
            if (gjfVar2 != gjfVar) {
                gjf gjfVar3 = new gjf();
                do {
                    ubf ubfVar = f;
                    ubfVar.c(gjfVar3, gjfVar2);
                    if (ubfVar.g(this, gjfVar2, gjfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(gjfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    gjfVar2 = this.c;
                } while (gjfVar2 != gjfVar);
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
