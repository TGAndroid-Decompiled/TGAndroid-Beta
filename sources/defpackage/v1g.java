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
public abstract class v1g implements uj6 {
    public static final boolean d;
    public static final Logger e;
    public static final kwf f;
    public static final Object h;
    public volatile Object a;
    public volatile p1g b;
    public volatile t1g c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        q1g q1gVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(v1g.class.getName());
        try {
            th = null;
            th2 = null;
            q1gVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                q1gVar = new q1g(AtomicReferenceFieldUpdater.newUpdater(t1g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(t1g.class, t1g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, t1g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, p1g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                q1gVar = new Object();
            }
        }
        f = q1gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(v1g v1gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = v1gVar.get();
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

    public static void g(v1g v1gVar) {
        for (t1g b = f.b(v1gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        v1gVar.d();
        p1g a = f.a(v1gVar);
        p1g p1gVar = null;
        while (a != null) {
            p1g p1gVar2 = a.c;
            a.c = p1gVar;
            p1gVar = a;
            a = p1gVar2;
        }
        while (p1gVar != null) {
            Runnable runnable = p1gVar.a;
            p1g p1gVar3 = p1gVar.c;
            runnable.getClass();
            Executor executor = p1gVar.b;
            executor.getClass();
            h(runnable, executor);
            p1gVar = p1gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ny6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof n1g)) {
            if (!(obj instanceof o1g)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((o1g) obj).a);
        }
        RuntimeException runtimeException = ((n1g) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return wz8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        p1g p1gVar;
        p1g p1gVar2 = p1g.d;
        if (executor != null) {
            if (!isDone() && (p1gVar = this.b) != p1gVar2) {
                p1g p1gVar3 = new p1g(runnable, executor);
                do {
                    p1gVar3.c = p1gVar;
                    if (f.e(this, p1gVar, p1gVar3)) {
                        return;
                    }
                    p1gVar = this.b;
                } while (p1gVar != p1gVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        ild.c("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        n1g n1gVar;
        n1g n1gVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                n1gVar2 = new n1g(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    n1gVar = n1g.c;
                } else {
                    n1gVar = n1g.d;
                }
                n1gVar2 = n1gVar;
                n1gVar2.getClass();
            }
            if (f.f(this, obj, n1gVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1g.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(t1g t1gVar) {
        t1gVar.a = null;
        while (true) {
            t1g t1gVar2 = this.c;
            if (t1gVar2 != t1g.c) {
                t1g t1gVar3 = null;
                while (t1gVar2 != null) {
                    t1g t1gVar4 = t1gVar2.b;
                    if (t1gVar2.a != null) {
                        t1gVar3 = t1gVar2;
                    } else if (t1gVar3 != null) {
                        t1gVar3.b = t1gVar4;
                        if (t1gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, t1gVar2, t1gVar4)) {
                    }
                    t1gVar2 = t1gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof n1g;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1g.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        t1g t1gVar = t1g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            t1g t1gVar2 = this.c;
            if (t1gVar2 != t1gVar) {
                t1g t1gVar3 = new t1g();
                do {
                    kwf kwfVar = f;
                    kwfVar.c(t1gVar3, t1gVar2);
                    if (kwfVar.g(this, t1gVar2, t1gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(t1gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    t1gVar2 = this.c;
                } while (t1gVar2 != t1gVar);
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
