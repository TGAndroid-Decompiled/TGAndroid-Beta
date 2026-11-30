package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class gwd extends ord implements mud {
    public mud n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof wqd)) {
            if (obj instanceof zqd) {
                Throwable th = ((zqd) obj).a;
                if (th == null) {
                    ord.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(zqd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == ord.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((wqd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof xqd)) {
            return true;
        }
        return false;
    }

    public static Object h(mud mudVar) {
        Object obj;
        Throwable d;
        if (mudVar instanceof gwd) {
            Object obj2 = ((gwd) mudVar).a;
            if (obj2 instanceof wqd) {
                wqd wqdVar = (wqd) obj2;
                if (wqdVar.a) {
                    RuntimeException runtimeException = wqdVar.b;
                    obj2 = runtimeException != null ? new wqd(false, runtimeException) : wqd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((mudVar instanceof ord) && (d = ((ord) mudVar).d()) != null) {
            return new zqd(d);
        } else {
            boolean isCancelled = mudVar.isCancelled();
            boolean z = true;
            if ((!ord.f) & isCancelled) {
                wqd wqdVar2 = wqd.d;
                Objects.requireNonNull(wqdVar2);
                return wqdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = mudVar.get();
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
                    return new zqd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new zqd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(mudVar)), e2));
                    }
                    return new wqd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new wqd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(mudVar)), e3));
                    }
                    return new zqd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new zqd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new wqd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(mudVar))));
            }
            if (obj == null) {
                return ord.d;
            }
            return obj;
        }
    }

    public static void j(gwd gwdVar) {
        boolean z;
        ard ardVar;
        ard ardVar2 = null;
        while (true) {
            gwdVar.getClass();
            for (ird b = ord.h.b(gwdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            mud mudVar = gwdVar.n;
            boolean z2 = gwdVar.a instanceof wqd;
            boolean z3 = true;
            if (mudVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = gwdVar.a;
                mudVar.cancel(((obj instanceof wqd) && ((wqd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = gwdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            gwdVar.n = null;
            gwdVar.r = null;
            ard ardVar3 = ardVar2;
            ard a = ord.h.a(gwdVar);
            ard ardVar4 = ardVar3;
            while (a != null) {
                ard ardVar5 = a.c;
                a.c = ardVar4;
                ardVar4 = a;
                a = ardVar5;
            }
            while (ardVar4 != null) {
                Runnable runnable = ardVar4.a;
                ardVar = ardVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof xqd) {
                    xqd xqdVar = (xqd) runnable;
                    gwdVar = xqdVar.a;
                    if (gwdVar.a == xqdVar) {
                        if (ord.h.f(gwdVar, xqdVar, h(xqdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ardVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ardVar4 = ardVar;
            }
            return;
            ardVar2 = ardVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            ord.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", me4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        ard ardVar;
        ard ardVar2 = ard.d;
        if (executor != null) {
            if (!isDone() && (ardVar = this.b) != ardVar2) {
                ard ardVar3 = new ard(runnable, executor);
                do {
                    ardVar3.c = ardVar;
                    if (!ord.h.e(this, ardVar, ardVar3)) {
                        ardVar = this.b;
                    } else {
                        return;
                    }
                } while (ardVar != ardVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        m6d.h("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        wqd wqdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof xqd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (ord.f) {
            wqdVar = new wqd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                wqdVar = wqd.c;
            } else {
                wqdVar = wqd.d;
            }
            Objects.requireNonNull(wqdVar);
        }
        boolean z5 = false;
        while (true) {
            if (ord.h.f(this, obj, wqdVar)) {
                j(this);
                if (!(obj instanceof xqd)) {
                    break;
                }
                mud mudVar = ((xqd) obj).b;
                if (mudVar instanceof gwd) {
                    this = (gwd) mudVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof xqd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    mudVar.cancel(z);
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
        if (this instanceof gwd) {
            Object obj = this.a;
            if (obj instanceof zqd) {
                return ((zqd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        mud mudVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (mudVar != null) {
            String y = me4.y("inputFuture=[", mudVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof wqd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        ird irdVar = ird.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            ird irdVar2 = this.c;
            if (irdVar2 != irdVar) {
                ird irdVar3 = new ird();
                do {
                    m8f m8fVar = ord.h;
                    m8fVar.c(irdVar3, irdVar2);
                    if (m8fVar.g(this, irdVar2, irdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(irdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    irdVar2 = this.c;
                } while (irdVar2 != irdVar);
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
