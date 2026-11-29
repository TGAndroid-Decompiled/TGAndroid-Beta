package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class twd extends asd implements yud {
    public yud n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ird)) {
            if (obj instanceof lrd) {
                Throwable th = ((lrd) obj).a;
                if (th == null) {
                    asd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(lrd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == asd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ird) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof jrd)) {
            return true;
        }
        return false;
    }

    public static Object h(yud yudVar) {
        Object obj;
        Throwable d;
        if (yudVar instanceof twd) {
            Object obj2 = ((twd) yudVar).a;
            if (obj2 instanceof ird) {
                ird irdVar = (ird) obj2;
                if (irdVar.a) {
                    RuntimeException runtimeException = irdVar.b;
                    obj2 = runtimeException != null ? new ird(false, runtimeException) : ird.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((yudVar instanceof asd) && (d = ((asd) yudVar).d()) != null) {
            return new lrd(d);
        } else {
            boolean isCancelled = yudVar.isCancelled();
            boolean z = true;
            if ((!asd.f) & isCancelled) {
                ird irdVar2 = ird.d;
                Objects.requireNonNull(irdVar2);
                return irdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = yudVar.get();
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
                    return new lrd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new lrd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(yudVar)), e2));
                    }
                    return new ird(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ird(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(yudVar)), e3));
                    }
                    return new lrd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new lrd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ird(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(yudVar))));
            }
            if (obj == null) {
                return asd.d;
            }
            return obj;
        }
    }

    public static void j(twd twdVar) {
        boolean z;
        mrd mrdVar;
        mrd mrdVar2 = null;
        while (true) {
            twdVar.getClass();
            for (urd b = asd.h.b(twdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            yud yudVar = twdVar.n;
            boolean z2 = twdVar.a instanceof ird;
            boolean z3 = true;
            if (yudVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = twdVar.a;
                yudVar.cancel(((obj instanceof ird) && ((ird) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = twdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            twdVar.n = null;
            twdVar.r = null;
            mrd mrdVar3 = mrdVar2;
            mrd a = asd.h.a(twdVar);
            mrd mrdVar4 = mrdVar3;
            while (a != null) {
                mrd mrdVar5 = a.c;
                a.c = mrdVar4;
                mrdVar4 = a;
                a = mrdVar5;
            }
            while (mrdVar4 != null) {
                Runnable runnable = mrdVar4.a;
                mrdVar = mrdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof jrd) {
                    jrd jrdVar = (jrd) runnable;
                    twdVar = jrdVar.a;
                    if (twdVar.a == jrdVar) {
                        if (asd.h.f(twdVar, jrdVar, h(jrdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = mrdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                mrdVar4 = mrdVar;
            }
            return;
            mrdVar2 = mrdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            asd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        mrd mrdVar;
        mrd mrdVar2 = mrd.d;
        if (executor != null) {
            if (!isDone() && (mrdVar = this.b) != mrdVar2) {
                mrd mrdVar3 = new mrd(runnable, executor);
                do {
                    mrdVar3.c = mrdVar;
                    if (!asd.h.e(this, mrdVar, mrdVar3)) {
                        mrdVar = this.b;
                    } else {
                        return;
                    }
                } while (mrdVar != mrdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        w3d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ird irdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof jrd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (asd.f) {
            irdVar = new ird(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                irdVar = ird.c;
            } else {
                irdVar = ird.d;
            }
            Objects.requireNonNull(irdVar);
        }
        boolean z5 = false;
        while (true) {
            if (asd.h.f(this, obj, irdVar)) {
                j(this);
                if (!(obj instanceof jrd)) {
                    break;
                }
                yud yudVar = ((jrd) obj).b;
                if (yudVar instanceof twd) {
                    this = (twd) yudVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof jrd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    yudVar.cancel(z);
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
        if (this instanceof twd) {
            Object obj = this.a;
            if (obj instanceof lrd) {
                return ((lrd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        yud yudVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (yudVar != null) {
            String y = te4.y("inputFuture=[", yudVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.twd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ird;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.twd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        urd urdVar = urd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            urd urdVar2 = this.c;
            if (urdVar2 != urdVar) {
                urd urdVar3 = new urd();
                do {
                    y8f y8fVar = asd.h;
                    y8fVar.c(urdVar3, urdVar2);
                    if (y8fVar.g(this, urdVar2, urdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(urdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    urdVar2 = this.c;
                } while (urdVar2 != urdVar);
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
