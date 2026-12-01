package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class czd extends lud implements ixd {
    public ixd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ttd)) {
            if (obj instanceof wtd) {
                Throwable th = ((wtd) obj).a;
                if (th == null) {
                    lud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(wtd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == lud.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ttd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof utd)) {
            return true;
        }
        return false;
    }

    public static Object h(ixd ixdVar) {
        Object obj;
        Throwable d;
        if (ixdVar instanceof czd) {
            Object obj2 = ((czd) ixdVar).a;
            if (obj2 instanceof ttd) {
                ttd ttdVar = (ttd) obj2;
                if (ttdVar.a) {
                    RuntimeException runtimeException = ttdVar.b;
                    obj2 = runtimeException != null ? new ttd(false, runtimeException) : ttd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((ixdVar instanceof lud) && (d = ((lud) ixdVar).d()) != null) {
            return new wtd(d);
        } else {
            boolean isCancelled = ixdVar.isCancelled();
            boolean z = true;
            if ((!lud.f) & isCancelled) {
                ttd ttdVar2 = ttd.d;
                Objects.requireNonNull(ttdVar2);
                return ttdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = ixdVar.get();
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
                    return new wtd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new wtd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(ixdVar)), e2));
                    }
                    return new ttd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ttd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ixdVar)), e3));
                    }
                    return new wtd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new wtd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ttd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ixdVar))));
            }
            if (obj == null) {
                return lud.d;
            }
            return obj;
        }
    }

    public static void j(czd czdVar) {
        boolean z;
        xtd xtdVar;
        xtd xtdVar2 = null;
        while (true) {
            czdVar.getClass();
            for (fud b = lud.h.b(czdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            ixd ixdVar = czdVar.n;
            boolean z2 = czdVar.a instanceof ttd;
            boolean z3 = true;
            if (ixdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = czdVar.a;
                ixdVar.cancel(((obj instanceof ttd) && ((ttd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = czdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            czdVar.n = null;
            czdVar.r = null;
            xtd xtdVar3 = xtdVar2;
            xtd a = lud.h.a(czdVar);
            xtd xtdVar4 = xtdVar3;
            while (a != null) {
                xtd xtdVar5 = a.c;
                a.c = xtdVar4;
                xtdVar4 = a;
                a = xtdVar5;
            }
            while (xtdVar4 != null) {
                Runnable runnable = xtdVar4.a;
                xtdVar = xtdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof utd) {
                    utd utdVar = (utd) runnable;
                    czdVar = utdVar.a;
                    if (czdVar.a == utdVar) {
                        if (lud.h.f(czdVar, utdVar, h(utdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = xtdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                xtdVar4 = xtdVar;
            }
            return;
            xtdVar2 = xtdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            lud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        xtd xtdVar;
        xtd xtdVar2 = xtd.d;
        if (executor != null) {
            if (!isDone() && (xtdVar = this.b) != xtdVar2) {
                xtd xtdVar3 = new xtd(runnable, executor);
                do {
                    xtdVar3.c = xtdVar;
                    if (!lud.h.e(this, xtdVar, xtdVar3)) {
                        xtdVar = this.b;
                    } else {
                        return;
                    }
                } while (xtdVar != xtdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        u5d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ttd ttdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof utd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (lud.f) {
            ttdVar = new ttd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                ttdVar = ttd.c;
            } else {
                ttdVar = ttd.d;
            }
            Objects.requireNonNull(ttdVar);
        }
        boolean z5 = false;
        while (true) {
            if (lud.h.f(this, obj, ttdVar)) {
                j(this);
                if (!(obj instanceof utd)) {
                    break;
                }
                ixd ixdVar = ((utd) obj).b;
                if (ixdVar instanceof czd) {
                    this = (czd) ixdVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof utd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    ixdVar.cancel(z);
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
        if (this instanceof czd) {
            Object obj = this.a;
            if (obj instanceof wtd) {
                return ((wtd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        ixd ixdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (ixdVar != null) {
            String o = rw6.o("inputFuture=[", ixdVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.czd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ttd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.czd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        fud fudVar = fud.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            fud fudVar2 = this.c;
            if (fudVar2 != fudVar) {
                fud fudVar3 = new fud();
                do {
                    lbf lbfVar = lud.h;
                    lbfVar.c(fudVar3, fudVar2);
                    if (lbfVar.g(this, fudVar2, fudVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(fudVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    fudVar2 = this.c;
                } while (fudVar2 != fudVar);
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
