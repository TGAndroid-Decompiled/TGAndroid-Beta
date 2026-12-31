package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class o2 extends u2 {
    public static void h(o2 o2Var, boolean z) {
        l2 l2Var = null;
        while (true) {
            for (t2 e = u2.h.e(o2Var); e != null; e = e.b) {
                Thread thread = e.a;
                if (thread != null) {
                    e.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            o2Var.f();
            l2 l2Var2 = l2Var;
            l2 d = u2.h.d(o2Var);
            l2 l2Var3 = l2Var2;
            while (d != null) {
                l2 l2Var4 = d.c;
                d.c = l2Var3;
                l2Var3 = d;
                d = l2Var4;
            }
            while (l2Var3 != null) {
                l2Var = l2Var3.c;
                Runnable runnable = l2Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof i2) {
                    i2 i2Var = (i2) runnable;
                    o2Var = i2Var.a;
                    if (o2Var.a == i2Var) {
                        if (u2.h.b(o2Var, i2Var, k(i2Var.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = l2Var3.b;
                    Objects.requireNonNull(executor);
                    i(runnable, executor);
                }
                l2Var3 = l2Var;
            }
            return;
        }
    }

    public static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger a = u2.e.a();
            Level level = Level.SEVERE;
            a.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object j(Object obj) {
        if (!(obj instanceof h2)) {
            if (!(obj instanceof k2)) {
                if (obj == u2.d) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((k2) obj).a);
        }
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(((h2) obj).b);
        throw cancellationException;
    }

    public static Object k(ib6 ib6Var) {
        Object obj;
        Throwable d;
        if (ib6Var instanceof m2) {
            Object obj2 = ((o2) ib6Var).a;
            if (obj2 instanceof h2) {
                h2 h2Var = (h2) obj2;
                if (h2Var.a) {
                    obj2 = h2Var.b != null ? new h2(false, h2Var.b) : h2.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((ib6Var instanceof u2) && (d = ((u2) ib6Var).d()) != null) {
            return new k2(d);
        } else {
            boolean isCancelled = ib6Var.isCancelled();
            boolean z = true;
            if ((!u2.f) & isCancelled) {
                h2 h2Var2 = h2.d;
                Objects.requireNonNull(h2Var2);
                return h2Var2;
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
                } catch (Error e) {
                    e = e;
                    return new k2(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new k2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + ib6Var, e2));
                    }
                    return new h2(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new h2(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ib6Var, e3));
                    }
                    return new k2(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new k2(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new h2(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ib6Var));
            } else if (obj == null) {
                return u2.d;
            } else {
                return obj;
            }
        }
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        l2 l2Var;
        l2 l2Var2 = l2.d;
        a7i.l(executor, "Executor was null.");
        if (!isDone() && (l2Var = this.b) != l2Var2) {
            l2 l2Var3 = new l2(runnable, executor);
            do {
                l2Var3.c = l2Var;
                if (u2.h.a(this, l2Var, l2Var3)) {
                    return;
                }
                l2Var = this.b;
            } while (l2Var != l2Var2);
            i(runnable, executor);
        }
        i(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        h2 h2Var;
        boolean z3;
        Object obj = this.a;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | (obj instanceof i2))) {
            return false;
        }
        if (u2.f) {
            h2Var = new h2(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                h2Var = h2.c;
            } else {
                h2Var = h2.d;
            }
            Objects.requireNonNull(h2Var);
        }
        boolean z4 = false;
        while (true) {
            if (u2.h.b(this, obj, h2Var)) {
                h(this, z);
                if (!(obj instanceof i2)) {
                    break;
                }
                ib6 ib6Var = ((i2) obj).b;
                if (ib6Var instanceof m2) {
                    this = (o2) ib6Var;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof i2)) {
                        break;
                    }
                    z4 = true;
                } else {
                    ib6Var.cancel(z);
                    break;
                }
            } else {
                obj = this.a;
                if (!(obj instanceof i2)) {
                    return z4;
                }
            }
        }
        return true;
    }

    @Override
    public final Throwable d() {
        if (this instanceof m2) {
            Object obj = this.a;
            if (obj instanceof k2) {
                return ((k2) obj).a;
            }
            return null;
        }
        return null;
    }

    public final void e(StringBuilder sb) {
        Object obj;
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        g(sb, obj);
        sb.append("]");
    }

    public final void g(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override
    public final java.lang.Object get(long r21, java.util.concurrent.TimeUnit r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    @Override
    public boolean isCancelled() {
        return this.a instanceof h2;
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
        return z & (!(obj instanceof i2));
    }

    public String l() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final boolean m(Object obj) {
        if (obj == null) {
            obj = u2.d;
        }
        if (!u2.h.b(this, null, obj)) {
            return false;
        }
        h(this, false);
        return true;
    }

    public final boolean n(Throwable th) {
        if (!u2.h.b(this, null, new k2(th))) {
            return false;
        }
        h(this, false);
        return true;
    }

    public final boolean o(ib6 ib6Var) {
        k2 k2Var;
        ib6Var.getClass();
        Object obj = this.a;
        if (obj == null) {
            if (ib6Var.isDone()) {
                if (u2.h.b(this, null, k(ib6Var))) {
                    h(this, false);
                    return true;
                }
                return false;
            }
            i2 i2Var = new i2(this, ib6Var);
            if (u2.h.b(this, null, i2Var)) {
                try {
                    ib6Var.b(i2Var, mq3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        k2Var = new k2(th);
                    } catch (Error | Exception unused) {
                        k2Var = k2.b;
                    }
                    u2.h.b(this, i2Var, k2Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof h2) {
            ib6Var.cancel(((h2) obj).a);
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2.toString():java.lang.String");
    }

    public void f() {
    }

    @Override
    public final Object get() {
        Object obj;
        t2 t2Var = t2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof i2))) {
                return j(obj2);
            }
            t2 t2Var2 = this.c;
            if (t2Var2 != t2Var) {
                t2 t2Var3 = new t2();
                do {
                    bzg bzgVar = u2.h;
                    bzgVar.f(t2Var3, t2Var2);
                    if (bzgVar.c(this, t2Var2, t2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(t2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof i2))));
                        return j(obj);
                    }
                    t2Var2 = this.c;
                } while (t2Var2 != t2Var);
                Object obj3 = this.a;
                Objects.requireNonNull(obj3);
                return j(obj3);
            }
            Object obj32 = this.a;
            Objects.requireNonNull(obj32);
            return j(obj32);
        }
        throw new InterruptedException();
    }
}
