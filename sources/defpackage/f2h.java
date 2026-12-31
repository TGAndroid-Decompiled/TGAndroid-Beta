package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class f2h extends oxg implements l0h {
    public l0h n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof xwg)) {
            if (obj instanceof zwg) {
                Throwable th = ((zwg) obj).a;
                if (th == null) {
                    oxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(zwg.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == oxg.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((xwg) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof ywg)) {
            return true;
        }
        return false;
    }

    public static Object h(l0h l0hVar) {
        Object obj;
        Throwable d;
        if (l0hVar instanceof f2h) {
            Object obj2 = ((f2h) l0hVar).a;
            if (obj2 instanceof xwg) {
                xwg xwgVar = (xwg) obj2;
                if (xwgVar.a) {
                    RuntimeException runtimeException = xwgVar.b;
                    obj2 = runtimeException != null ? new xwg(false, runtimeException) : xwg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((l0hVar instanceof oxg) && (d = ((oxg) l0hVar).d()) != null) {
            return new zwg(d);
        } else {
            boolean isCancelled = l0hVar.isCancelled();
            boolean z = true;
            if ((!oxg.f) & isCancelled) {
                xwg xwgVar2 = xwg.d;
                Objects.requireNonNull(xwgVar2);
                return xwgVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = l0hVar.get();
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
                    return new zwg(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new zwg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(l0hVar)), e2));
                    }
                    return new xwg(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new xwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(l0hVar)), e3));
                    }
                    return new zwg(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new zwg(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new xwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(l0hVar))));
            }
            if (obj == null) {
                return oxg.d;
            }
            return obj;
        }
    }

    public static void j(f2h f2hVar) {
        boolean z;
        axg axgVar;
        axg axgVar2 = null;
        while (true) {
            f2hVar.getClass();
            for (ixg b = oxg.h.b(f2hVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            l0h l0hVar = f2hVar.n;
            boolean z2 = f2hVar.a instanceof xwg;
            boolean z3 = true;
            if (l0hVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = f2hVar.a;
                l0hVar.cancel(((obj instanceof xwg) && ((xwg) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = f2hVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            f2hVar.n = null;
            f2hVar.r = null;
            axg axgVar3 = axgVar2;
            axg a = oxg.h.a(f2hVar);
            axg axgVar4 = axgVar3;
            while (a != null) {
                axg axgVar5 = a.c;
                a.c = axgVar4;
                axgVar4 = a;
                a = axgVar5;
            }
            while (axgVar4 != null) {
                Runnable runnable = axgVar4.a;
                axgVar = axgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ywg) {
                    ywg ywgVar = (ywg) runnable;
                    f2hVar = ywgVar.a;
                    if (f2hVar.a == ywgVar) {
                        if (oxg.h.f(f2hVar, ywgVar, h(ywgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = axgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                axgVar4 = axgVar;
            }
            return;
            axgVar2 = axgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            oxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zo6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        axg axgVar;
        axg axgVar2 = axg.d;
        if (executor != null) {
            if (!isDone() && (axgVar = this.b) != axgVar2) {
                axg axgVar3 = new axg(runnable, executor);
                do {
                    axgVar3.c = axgVar;
                    if (!oxg.h.e(this, axgVar, axgVar3)) {
                        axgVar = this.b;
                    } else {
                        return;
                    }
                } while (axgVar != axgVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        scg.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        xwg xwgVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof ywg;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (oxg.f) {
            xwgVar = new xwg(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                xwgVar = xwg.c;
            } else {
                xwgVar = xwg.d;
            }
            Objects.requireNonNull(xwgVar);
        }
        boolean z5 = false;
        while (true) {
            if (oxg.h.f(this, obj, xwgVar)) {
                j(this);
                if (!(obj instanceof ywg)) {
                    break;
                }
                l0h l0hVar = ((ywg) obj).b;
                if (l0hVar instanceof f2h) {
                    this = (f2h) l0hVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof ywg)) {
                        break;
                    }
                    z5 = true;
                } else {
                    l0hVar.cancel(z);
                    break;
                }
            } else {
                obj = this.a;
                if (g(obj)) {
                    return z5;
                }
            }
        }
        return true;
    }

    @Override
    public final Throwable d() {
        if (this instanceof f2h) {
            Object obj = this.a;
            if (obj instanceof zwg) {
                return ((zwg) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        l0h l0hVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (l0hVar != null) {
            String o = zo6.o("inputFuture=[", l0hVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return o + ", remaining delay=[" + delay + " ms]";
                }
            }
            return o;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2h.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(StringBuilder sb) {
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
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof xwg;
    }

    @Override
    public final boolean isDone() {
        boolean z;
        Object obj = this.a;
        boolean g = g(obj);
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return z & g;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2h.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        ixg ixgVar = ixg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            ixg ixgVar2 = this.c;
            if (ixgVar2 != ixgVar) {
                ixg ixgVar3 = new ixg();
                do {
                    uhi uhiVar = oxg.h;
                    uhiVar.c(ixgVar3, ixgVar2);
                    if (uhiVar.g(this, ixgVar2, ixgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ixgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ixgVar2 = this.c;
                } while (ixgVar2 != ixgVar);
                Object obj3 = this.a;
                Objects.requireNonNull(obj3);
                return e(obj3);
            }
            Object obj32 = this.a;
            Objects.requireNonNull(obj32);
            return e(obj32);
        }
        throw new InterruptedException();
    }
}
