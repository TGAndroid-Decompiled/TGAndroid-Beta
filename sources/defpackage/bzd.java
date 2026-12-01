package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class bzd extends kud implements hxd {
    public hxd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof std)) {
            if (obj instanceof vtd) {
                Throwable th = ((vtd) obj).a;
                if (th == null) {
                    kud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(vtd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == kud.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((std) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof ttd)) {
            return true;
        }
        return false;
    }

    public static Object h(hxd hxdVar) {
        Object obj;
        Throwable d;
        if (hxdVar instanceof bzd) {
            Object obj2 = ((bzd) hxdVar).a;
            if (obj2 instanceof std) {
                std stdVar = (std) obj2;
                if (stdVar.a) {
                    RuntimeException runtimeException = stdVar.b;
                    obj2 = runtimeException != null ? new std(false, runtimeException) : std.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((hxdVar instanceof kud) && (d = ((kud) hxdVar).d()) != null) {
            return new vtd(d);
        } else {
            boolean isCancelled = hxdVar.isCancelled();
            boolean z = true;
            if ((!kud.f) & isCancelled) {
                std stdVar2 = std.d;
                Objects.requireNonNull(stdVar2);
                return stdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = hxdVar.get();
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
                    return new vtd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new vtd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(hxdVar)), e2));
                    }
                    return new std(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new std(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxdVar)), e3));
                    }
                    return new vtd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new vtd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new std(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxdVar))));
            }
            if (obj == null) {
                return kud.d;
            }
            return obj;
        }
    }

    public static void j(bzd bzdVar) {
        boolean z;
        wtd wtdVar;
        wtd wtdVar2 = null;
        while (true) {
            bzdVar.getClass();
            for (eud b = kud.h.b(bzdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hxd hxdVar = bzdVar.n;
            boolean z2 = bzdVar.a instanceof std;
            boolean z3 = true;
            if (hxdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = bzdVar.a;
                hxdVar.cancel(((obj instanceof std) && ((std) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = bzdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            bzdVar.n = null;
            bzdVar.r = null;
            wtd wtdVar3 = wtdVar2;
            wtd a = kud.h.a(bzdVar);
            wtd wtdVar4 = wtdVar3;
            while (a != null) {
                wtd wtdVar5 = a.c;
                a.c = wtdVar4;
                wtdVar4 = a;
                a = wtdVar5;
            }
            while (wtdVar4 != null) {
                Runnable runnable = wtdVar4.a;
                wtdVar = wtdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ttd) {
                    ttd ttdVar = (ttd) runnable;
                    bzdVar = ttdVar.a;
                    if (bzdVar.a == ttdVar) {
                        if (kud.h.f(bzdVar, ttdVar, h(ttdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = wtdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                wtdVar4 = wtdVar;
            }
            return;
            wtdVar2 = wtdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", of4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        wtd wtdVar;
        wtd wtdVar2 = wtd.d;
        if (executor != null) {
            if (!isDone() && (wtdVar = this.b) != wtdVar2) {
                wtd wtdVar3 = new wtd(runnable, executor);
                do {
                    wtdVar3.c = wtdVar;
                    if (!kud.h.e(this, wtdVar, wtdVar3)) {
                        wtdVar = this.b;
                    } else {
                        return;
                    }
                } while (wtdVar != wtdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        s5d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        std stdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof ttd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (kud.f) {
            stdVar = new std(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                stdVar = std.c;
            } else {
                stdVar = std.d;
            }
            Objects.requireNonNull(stdVar);
        }
        boolean z5 = false;
        while (true) {
            if (kud.h.f(this, obj, stdVar)) {
                j(this);
                if (!(obj instanceof ttd)) {
                    break;
                }
                hxd hxdVar = ((ttd) obj).b;
                if (hxdVar instanceof bzd) {
                    this = (bzd) hxdVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof ttd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    hxdVar.cancel(z);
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
        if (this instanceof bzd) {
            Object obj = this.a;
            if (obj instanceof vtd) {
                return ((vtd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        hxd hxdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (hxdVar != null) {
            String o = sw6.o("inputFuture=[", hxdVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bzd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof std;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bzd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        eud eudVar = eud.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            eud eudVar2 = this.c;
            if (eudVar2 != eudVar) {
                eud eudVar3 = new eud();
                do {
                    kbf kbfVar = kud.h;
                    kbfVar.c(eudVar3, eudVar2);
                    if (kbfVar.g(this, eudVar2, eudVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(eudVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    eudVar2 = this.c;
                } while (eudVar2 != eudVar);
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
