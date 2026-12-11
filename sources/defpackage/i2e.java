package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class i2e extends qxd implements n0e {
    public n0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ywd)) {
            if (obj instanceof bxd) {
                Throwable th = ((bxd) obj).a;
                if (th == null) {
                    qxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(bxd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == qxd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ywd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof zwd)) {
            return true;
        }
        return false;
    }

    public static Object h(n0e n0eVar) {
        Object obj;
        Throwable d;
        if (n0eVar instanceof i2e) {
            Object obj2 = ((i2e) n0eVar).a;
            if (obj2 instanceof ywd) {
                ywd ywdVar = (ywd) obj2;
                if (ywdVar.a) {
                    RuntimeException runtimeException = ywdVar.b;
                    obj2 = runtimeException != null ? new ywd(false, runtimeException) : ywd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((n0eVar instanceof qxd) && (d = ((qxd) n0eVar).d()) != null) {
            return new bxd(d);
        } else {
            boolean isCancelled = n0eVar.isCancelled();
            boolean z = true;
            if ((!qxd.f) & isCancelled) {
                ywd ywdVar2 = ywd.d;
                Objects.requireNonNull(ywdVar2);
                return ywdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = n0eVar.get();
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
                    return new bxd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new bxd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(n0eVar)), e2));
                    }
                    return new ywd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ywd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(n0eVar)), e3));
                    }
                    return new bxd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new bxd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ywd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(n0eVar))));
            }
            if (obj == null) {
                return qxd.d;
            }
            return obj;
        }
    }

    public static void j(i2e i2eVar) {
        boolean z;
        cxd cxdVar;
        cxd cxdVar2 = null;
        while (true) {
            i2eVar.getClass();
            for (kxd b = qxd.h.b(i2eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            n0e n0eVar = i2eVar.n;
            boolean z2 = i2eVar.a instanceof ywd;
            boolean z3 = true;
            if (n0eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = i2eVar.a;
                n0eVar.cancel(((obj instanceof ywd) && ((ywd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = i2eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            i2eVar.n = null;
            i2eVar.r = null;
            cxd cxdVar3 = cxdVar2;
            cxd a = qxd.h.a(i2eVar);
            cxd cxdVar4 = cxdVar3;
            while (a != null) {
                cxd cxdVar5 = a.c;
                a.c = cxdVar4;
                cxdVar4 = a;
                a = cxdVar5;
            }
            while (cxdVar4 != null) {
                Runnable runnable = cxdVar4.a;
                cxdVar = cxdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof zwd) {
                    zwd zwdVar = (zwd) runnable;
                    i2eVar = zwdVar.a;
                    if (i2eVar.a == zwdVar) {
                        if (qxd.h.f(i2eVar, zwdVar, h(zwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = cxdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                cxdVar4 = cxdVar;
            }
            return;
            cxdVar2 = cxdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            qxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ah4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        cxd cxdVar;
        cxd cxdVar2 = cxd.d;
        if (executor != null) {
            if (!isDone() && (cxdVar = this.b) != cxdVar2) {
                cxd cxdVar3 = new cxd(runnable, executor);
                do {
                    cxdVar3.c = cxdVar;
                    if (!qxd.h.e(this, cxdVar, cxdVar3)) {
                        cxdVar = this.b;
                    } else {
                        return;
                    }
                } while (cxdVar != cxdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        t8d.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ywd ywdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof zwd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (qxd.f) {
            ywdVar = new ywd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                ywdVar = ywd.c;
            } else {
                ywdVar = ywd.d;
            }
            Objects.requireNonNull(ywdVar);
        }
        boolean z5 = false;
        while (true) {
            if (qxd.h.f(this, obj, ywdVar)) {
                j(this);
                if (!(obj instanceof zwd)) {
                    break;
                }
                n0e n0eVar = ((zwd) obj).b;
                if (n0eVar instanceof i2e) {
                    this = (i2e) n0eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof zwd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    n0eVar.cancel(z);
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
        if (this instanceof i2e) {
            Object obj = this.a;
            if (obj instanceof bxd) {
                return ((bxd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        n0e n0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (n0eVar != null) {
            String y = ah4.y("inputFuture=[", n0eVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i2e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ywd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i2e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        kxd kxdVar = kxd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            kxd kxdVar2 = this.c;
            if (kxdVar2 != kxdVar) {
                kxd kxdVar3 = new kxd();
                do {
                    vef vefVar = qxd.h;
                    vefVar.c(kxdVar3, kxdVar2);
                    if (vefVar.g(this, kxdVar2, kxdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(kxdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    kxdVar2 = this.c;
                } while (kxdVar2 != kxdVar);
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
