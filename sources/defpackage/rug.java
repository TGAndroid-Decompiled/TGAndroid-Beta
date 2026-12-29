package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class rug extends aqg implements xsg {
    public xsg n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ipg)) {
            if (obj instanceof lpg) {
                Throwable th = ((lpg) obj).a;
                if (th == null) {
                    aqg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(lpg.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == aqg.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ipg) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof jpg)) {
            return true;
        }
        return false;
    }

    public static Object h(xsg xsgVar) {
        Object obj;
        Throwable d;
        if (xsgVar instanceof rug) {
            Object obj2 = ((rug) xsgVar).a;
            if (obj2 instanceof ipg) {
                ipg ipgVar = (ipg) obj2;
                if (ipgVar.a) {
                    RuntimeException runtimeException = ipgVar.b;
                    obj2 = runtimeException != null ? new ipg(false, runtimeException) : ipg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((xsgVar instanceof aqg) && (d = ((aqg) xsgVar).d()) != null) {
            return new lpg(d);
        } else {
            boolean isCancelled = xsgVar.isCancelled();
            boolean z = true;
            if ((!aqg.f) & isCancelled) {
                ipg ipgVar2 = ipg.d;
                Objects.requireNonNull(ipgVar2);
                return ipgVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = xsgVar.get();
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
                    return new lpg(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new lpg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(xsgVar)), e2));
                    }
                    return new ipg(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ipg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xsgVar)), e3));
                    }
                    return new lpg(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new lpg(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ipg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xsgVar))));
            }
            if (obj == null) {
                return aqg.d;
            }
            return obj;
        }
    }

    public static void j(rug rugVar) {
        boolean z;
        mpg mpgVar;
        mpg mpgVar2 = null;
        while (true) {
            rugVar.getClass();
            for (upg b = aqg.h.b(rugVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            xsg xsgVar = rugVar.n;
            boolean z2 = rugVar.a instanceof ipg;
            boolean z3 = true;
            if (xsgVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = rugVar.a;
                xsgVar.cancel(((obj instanceof ipg) && ((ipg) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = rugVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            rugVar.n = null;
            rugVar.r = null;
            mpg mpgVar3 = mpgVar2;
            mpg a = aqg.h.a(rugVar);
            mpg mpgVar4 = mpgVar3;
            while (a != null) {
                mpg mpgVar5 = a.c;
                a.c = mpgVar4;
                mpgVar4 = a;
                a = mpgVar5;
            }
            while (mpgVar4 != null) {
                Runnable runnable = mpgVar4.a;
                mpgVar = mpgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof jpg) {
                    jpg jpgVar = (jpg) runnable;
                    rugVar = jpgVar.a;
                    if (rugVar.a == jpgVar) {
                        if (aqg.h.f(rugVar, jpgVar, h(jpgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = mpgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                mpgVar4 = mpgVar;
            }
            return;
            mpgVar2 = mpgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            aqg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        mpg mpgVar;
        mpg mpgVar2 = mpg.d;
        if (executor != null) {
            if (!isDone() && (mpgVar = this.b) != mpgVar2) {
                mpg mpgVar3 = new mpg(runnable, executor);
                do {
                    mpgVar3.c = mpgVar;
                    if (!aqg.h.e(this, mpgVar, mpgVar3)) {
                        mpgVar = this.b;
                    } else {
                        return;
                    }
                } while (mpgVar != mpgVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        i3g.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ipg ipgVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof jpg;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (aqg.f) {
            ipgVar = new ipg(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                ipgVar = ipg.c;
            } else {
                ipgVar = ipg.d;
            }
            Objects.requireNonNull(ipgVar);
        }
        boolean z5 = false;
        while (true) {
            if (aqg.h.f(this, obj, ipgVar)) {
                j(this);
                if (!(obj instanceof jpg)) {
                    break;
                }
                xsg xsgVar = ((jpg) obj).b;
                if (xsgVar instanceof rug) {
                    this = (rug) xsgVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof jpg)) {
                        break;
                    }
                    z5 = true;
                } else {
                    xsgVar.cancel(z);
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
        if (this instanceof rug) {
            Object obj = this.a;
            if (obj instanceof lpg) {
                return ((lpg) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        xsg xsgVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (xsgVar != null) {
            String o = zt6.o("inputFuture=[", xsgVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rug.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ipg;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rug.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        upg upgVar = upg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            upg upgVar2 = this.c;
            if (upgVar2 != upgVar) {
                upg upgVar3 = new upg();
                do {
                    a8i a8iVar = aqg.h;
                    a8iVar.c(upgVar3, upgVar2);
                    if (a8iVar.g(this, upgVar2, upgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(upgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    upgVar2 = this.c;
                } while (upgVar2 != upgVar);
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
