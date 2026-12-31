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
public abstract class d4 implements ib6 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(d4.class.getName());
    public static final lzg f;
    public static final Object h;
    public volatile Object a;
    public volatile y3 b;
    public volatile c4 c;

    static {
        z3 z3Var;
        try {
            th = null;
            z3Var = new z3(AtomicReferenceFieldUpdater.newUpdater(c4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(c4.class, c4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(d4.class, c4.class, "c"), AtomicReferenceFieldUpdater.newUpdater(d4.class, y3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(d4.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            z3Var = new Object();
        }
        f = z3Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void e(d4 d4Var) {
        y3 y3Var;
        y3 y3Var2;
        y3 y3Var3 = null;
        while (true) {
            c4 c4Var = d4Var.c;
            if (f.c(d4Var, c4Var, c4.c)) {
                while (c4Var != null) {
                    Thread thread = c4Var.a;
                    if (thread != null) {
                        c4Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    c4Var = c4Var.b;
                }
                d4Var.d();
                do {
                    y3Var = d4Var.b;
                } while (!f.a(d4Var, y3Var, y3.d));
                while (true) {
                    y3Var2 = y3Var3;
                    y3Var3 = y3Var;
                    if (y3Var3 == null) {
                        break;
                    }
                    y3Var = y3Var3.c;
                    y3Var3.c = y3Var2;
                }
                while (y3Var2 != null) {
                    y3Var3 = y3Var2.c;
                    Runnable runnable = y3Var2.a;
                    if (runnable instanceof a4) {
                        a4 a4Var = (a4) runnable;
                        d4Var = a4Var.a;
                        if (d4Var.a == a4Var) {
                            if (f.b(d4Var, a4Var, h(a4Var.b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        f(runnable, y3Var2.b);
                    }
                    y3Var2 = y3Var3;
                }
                return;
            }
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Level level = Level.SEVERE;
            e.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) {
        if (!(obj instanceof v3)) {
            if (!(obj instanceof x3)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((x3) obj).a);
        }
        CancellationException cancellationException = ((v3) obj).b;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public static Object h(ib6 ib6Var) {
        Object obj;
        if (ib6Var instanceof d4) {
            Object obj2 = ((d4) ib6Var).a;
            if (obj2 instanceof v3) {
                v3 v3Var = (v3) obj2;
                if (v3Var.a) {
                    if (v3Var.b != null) {
                        return new v3(false, v3Var.b);
                    }
                    return v3.d;
                }
                return obj2;
            }
            return obj2;
        }
        boolean isCancelled = ib6Var.isCancelled();
        boolean z = true;
        if ((!d) & isCancelled) {
            return v3.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = ib6Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e2) {
                if (!isCancelled) {
                    return new x3(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + ib6Var, e2));
                }
                return new v3(false, e2);
            } catch (ExecutionException e3) {
                return new x3(e3.getCause());
            } catch (Throwable th2) {
                return new x3(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (obj == null) {
            return h;
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        Object obj;
        String valueOf;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(obj);
        }
        sb.append(valueOf);
        sb.append("]");
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        y3 y3Var = this.b;
        y3 y3Var2 = y3.d;
        if (y3Var != y3Var2) {
            y3 y3Var3 = new y3(runnable, executor);
            do {
                y3Var3.c = y3Var;
                if (f.a(this, y3Var, y3Var3)) {
                    return;
                }
                y3Var = this.b;
            } while (y3Var != y3Var2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        v3 v3Var;
        boolean z3;
        Object obj = this.a;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | (obj instanceof a4))) {
            return false;
        }
        if (d) {
            v3Var = new v3(z, new CancellationException("Future.cancel() was called."));
        } else if (z) {
            v3Var = v3.c;
        } else {
            v3Var = v3.d;
        }
        boolean z4 = false;
        while (true) {
            if (f.b(this, obj, v3Var)) {
                e(this);
                if (!(obj instanceof a4)) {
                    break;
                }
                ib6 ib6Var = ((a4) obj).b;
                if (ib6Var instanceof d4) {
                    this = (d4) ib6Var;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof a4)) {
                        break;
                    }
                    z4 = true;
                } else {
                    ib6Var.cancel(z);
                    break;
                }
            } else {
                obj = this.a;
                if (!(obj instanceof a4)) {
                    return z4;
                }
            }
        }
        return true;
    }

    @Override
    public final java.lang.Object get(long r19, java.util.concurrent.TimeUnit r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d4.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public String i() {
        String valueOf;
        Object obj = this.a;
        if (obj instanceof a4) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ib6 ib6Var = ((a4) obj).b;
            if (ib6Var == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(ib6Var);
            }
            return c50.k(sb, valueOf, "]");
        } else if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        } else {
            return null;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof v3;
    }

    @Override
    public final boolean isDone() {
        Object obj;
        boolean z;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        return z & (!(obj instanceof a4));
    }

    public final void j(c4 c4Var) {
        c4Var.a = null;
        while (true) {
            c4 c4Var2 = this.c;
            if (c4Var2 != c4.c) {
                c4 c4Var3 = null;
                while (c4Var2 != null) {
                    c4 c4Var4 = c4Var2.b;
                    if (c4Var2.a != null) {
                        c4Var3 = c4Var2;
                    } else if (c4Var3 != null) {
                        c4Var3.b = c4Var4;
                        if (c4Var3.a == null) {
                            break;
                        }
                    } else if (f.c(this, c4Var2, c4Var4)) {
                    }
                    c4Var2 = c4Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean k(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (f.b(this, null, obj)) {
            e(this);
            return true;
        }
        return false;
    }

    public final boolean l(Throwable th) {
        if (f.b(this, null, new x3(th))) {
            e(this);
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof v3) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = i();
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                qp8.A("PENDING, info=[", str, "]", sb);
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        c4 c4Var = c4.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof a4))) {
                return g(obj2);
            }
            c4 c4Var2 = this.c;
            if (c4Var2 != c4Var) {
                c4 c4Var3 = new c4();
                do {
                    lzg lzgVar = f;
                    lzgVar.d(c4Var3, c4Var2);
                    if (lzgVar.c(this, c4Var2, c4Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                j(c4Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof a4))));
                        return g(obj);
                    }
                    c4Var2 = this.c;
                } while (c4Var2 != c4Var);
                return g(this.a);
            }
            return g(this.a);
        }
        throw new InterruptedException();
    }
}
