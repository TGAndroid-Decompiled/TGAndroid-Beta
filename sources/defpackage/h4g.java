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
public abstract class h4g implements dl6 {
    public static final boolean d;
    public static final Logger e;
    public static final xyf f;
    public static final Object h;
    public volatile Object a;
    public volatile b4g b;
    public volatile f4g c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        c4g c4gVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(h4g.class.getName());
        try {
            th = null;
            th2 = null;
            c4gVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                c4gVar = new c4g(AtomicReferenceFieldUpdater.newUpdater(f4g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f4g.class, f4g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, f4g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, b4g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                c4gVar = new Object();
            }
        }
        f = c4gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(h4g h4gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = h4gVar.get();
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

    public static void g(h4g h4gVar) {
        for (f4g b = f.b(h4gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        h4gVar.d();
        b4g a = f.a(h4gVar);
        b4g b4gVar = null;
        while (a != null) {
            b4g b4gVar2 = a.c;
            a.c = b4gVar;
            b4gVar = a;
            a = b4gVar2;
        }
        while (b4gVar != null) {
            Runnable runnable = b4gVar.a;
            b4g b4gVar3 = b4gVar.c;
            runnable.getClass();
            Executor executor = b4gVar.b;
            executor.getClass();
            h(runnable, executor);
            b4gVar = b4gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", yz6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof z3g)) {
            if (!(obj instanceof a4g)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((a4g) obj).a);
        }
        RuntimeException runtimeException = ((z3g) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return j19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        b4g b4gVar;
        b4g b4gVar2 = b4g.d;
        if (executor != null) {
            if (!isDone() && (b4gVar = this.b) != b4gVar2) {
                b4g b4gVar3 = new b4g(runnable, executor);
                do {
                    b4gVar3.c = b4gVar;
                    if (f.e(this, b4gVar, b4gVar3)) {
                        return;
                    }
                    b4gVar = this.b;
                } while (b4gVar != b4gVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        uod.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        z3g z3gVar;
        z3g z3gVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                z3gVar2 = new z3g(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    z3gVar = z3g.c;
                } else {
                    z3gVar = z3g.d;
                }
                z3gVar2 = z3gVar;
                z3gVar2.getClass();
            }
            if (f.f(this, obj, z3gVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4g.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(f4g f4gVar) {
        f4gVar.a = null;
        while (true) {
            f4g f4gVar2 = this.c;
            if (f4gVar2 != f4g.c) {
                f4g f4gVar3 = null;
                while (f4gVar2 != null) {
                    f4g f4gVar4 = f4gVar2.b;
                    if (f4gVar2.a != null) {
                        f4gVar3 = f4gVar2;
                    } else if (f4gVar3 != null) {
                        f4gVar3.b = f4gVar4;
                        if (f4gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, f4gVar2, f4gVar4)) {
                    }
                    f4gVar2 = f4gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof z3g;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h4g.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        f4g f4gVar = f4g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            f4g f4gVar2 = this.c;
            if (f4gVar2 != f4gVar) {
                f4g f4gVar3 = new f4g();
                do {
                    xyf xyfVar = f;
                    xyfVar.c(f4gVar3, f4gVar2);
                    if (xyfVar.g(this, f4gVar2, f4gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(f4gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    f4gVar2 = this.c;
                } while (f4gVar2 != f4gVar);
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
