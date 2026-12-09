package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class p2e extends xxd implements u0e {
    public u0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof fxd)) {
            if (obj instanceof ixd) {
                Throwable th = ((ixd) obj).a;
                if (th == null) {
                    xxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(ixd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == xxd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((fxd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof gxd)) {
            return true;
        }
        return false;
    }

    public static Object h(u0e u0eVar) {
        Object obj;
        Throwable d;
        if (u0eVar instanceof p2e) {
            Object obj2 = ((p2e) u0eVar).a;
            if (obj2 instanceof fxd) {
                fxd fxdVar = (fxd) obj2;
                if (fxdVar.a) {
                    RuntimeException runtimeException = fxdVar.b;
                    obj2 = runtimeException != null ? new fxd(false, runtimeException) : fxd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((u0eVar instanceof xxd) && (d = ((xxd) u0eVar).d()) != null) {
            return new ixd(d);
        } else {
            boolean isCancelled = u0eVar.isCancelled();
            boolean z = true;
            if ((!xxd.f) & isCancelled) {
                fxd fxdVar2 = fxd.d;
                Objects.requireNonNull(fxdVar2);
                return fxdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = u0eVar.get();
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
                    return new ixd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new ixd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(u0eVar)), e2));
                    }
                    return new fxd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new fxd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u0eVar)), e3));
                    }
                    return new ixd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new ixd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new fxd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u0eVar))));
            }
            if (obj == null) {
                return xxd.d;
            }
            return obj;
        }
    }

    public static void j(p2e p2eVar) {
        boolean z;
        jxd jxdVar;
        jxd jxdVar2 = null;
        while (true) {
            p2eVar.getClass();
            for (rxd b = xxd.h.b(p2eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            u0e u0eVar = p2eVar.n;
            boolean z2 = p2eVar.a instanceof fxd;
            boolean z3 = true;
            if (u0eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = p2eVar.a;
                u0eVar.cancel(((obj instanceof fxd) && ((fxd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = p2eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            p2eVar.n = null;
            p2eVar.r = null;
            jxd jxdVar3 = jxdVar2;
            jxd a = xxd.h.a(p2eVar);
            jxd jxdVar4 = jxdVar3;
            while (a != null) {
                jxd jxdVar5 = a.c;
                a.c = jxdVar4;
                jxdVar4 = a;
                a = jxdVar5;
            }
            while (jxdVar4 != null) {
                Runnable runnable = jxdVar4.a;
                jxdVar = jxdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof gxd) {
                    gxd gxdVar = (gxd) runnable;
                    p2eVar = gxdVar.a;
                    if (p2eVar.a == gxdVar) {
                        if (xxd.h.f(p2eVar, gxdVar, h(gxdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = jxdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                jxdVar4 = jxdVar;
            }
            return;
            jxdVar2 = jxdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            xxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", bh4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        jxd jxdVar;
        jxd jxdVar2 = jxd.d;
        if (executor != null) {
            if (!isDone() && (jxdVar = this.b) != jxdVar2) {
                jxd jxdVar3 = new jxd(runnable, executor);
                do {
                    jxdVar3.c = jxdVar;
                    if (!xxd.h.e(this, jxdVar, jxdVar3)) {
                        jxdVar = this.b;
                    } else {
                        return;
                    }
                } while (jxdVar != jxdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        c9d.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        fxd fxdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof gxd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (xxd.f) {
            fxdVar = new fxd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                fxdVar = fxd.c;
            } else {
                fxdVar = fxd.d;
            }
            Objects.requireNonNull(fxdVar);
        }
        boolean z5 = false;
        while (true) {
            if (xxd.h.f(this, obj, fxdVar)) {
                j(this);
                if (!(obj instanceof gxd)) {
                    break;
                }
                u0e u0eVar = ((gxd) obj).b;
                if (u0eVar instanceof p2e) {
                    this = (p2e) u0eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof gxd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    u0eVar.cancel(z);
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
        if (this instanceof p2e) {
            Object obj = this.a;
            if (obj instanceof ixd) {
                return ((ixd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        u0e u0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (u0eVar != null) {
            String y = bh4.y("inputFuture=[", u0eVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return y + ", remaining delay=[" + delay + " ms]";
                }
            }
            return y;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof fxd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p2e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        rxd rxdVar = rxd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            rxd rxdVar2 = this.c;
            if (rxdVar2 != rxdVar) {
                rxd rxdVar3 = new rxd();
                do {
                    dff dffVar = xxd.h;
                    dffVar.c(rxdVar3, rxdVar2);
                    if (dffVar.g(this, rxdVar2, rxdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(rxdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    rxdVar2 = this.c;
                } while (rxdVar2 != rxdVar);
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
