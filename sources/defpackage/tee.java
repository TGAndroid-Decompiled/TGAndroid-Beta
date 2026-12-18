package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class tee extends cae implements zce {
    public zce n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof k9e)) {
            if (obj instanceof n9e) {
                Throwable th = ((n9e) obj).a;
                if (th == null) {
                    cae.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(n9e.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == cae.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((k9e) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof l9e)) {
            return true;
        }
        return false;
    }

    public static Object h(zce zceVar) {
        Object obj;
        Throwable d;
        if (zceVar instanceof tee) {
            Object obj2 = ((tee) zceVar).a;
            if (obj2 instanceof k9e) {
                k9e k9eVar = (k9e) obj2;
                if (k9eVar.a) {
                    RuntimeException runtimeException = k9eVar.b;
                    obj2 = runtimeException != null ? new k9e(false, runtimeException) : k9e.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((zceVar instanceof cae) && (d = ((cae) zceVar).d()) != null) {
            return new n9e(d);
        } else {
            boolean isCancelled = zceVar.isCancelled();
            boolean z = true;
            if ((!cae.f) & isCancelled) {
                k9e k9eVar2 = k9e.d;
                Objects.requireNonNull(k9eVar2);
                return k9eVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = zceVar.get();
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
                    return new n9e(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new n9e(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(zceVar)), e2));
                    }
                    return new k9e(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new k9e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zceVar)), e3));
                    }
                    return new n9e(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new n9e(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new k9e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zceVar))));
            }
            if (obj == null) {
                return cae.d;
            }
            return obj;
        }
    }

    public static void j(tee teeVar) {
        boolean z;
        o9e o9eVar;
        o9e o9eVar2 = null;
        while (true) {
            teeVar.getClass();
            for (w9e b = cae.h.b(teeVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            zce zceVar = teeVar.n;
            boolean z2 = teeVar.a instanceof k9e;
            boolean z3 = true;
            if (zceVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = teeVar.a;
                zceVar.cancel(((obj instanceof k9e) && ((k9e) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = teeVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            teeVar.n = null;
            teeVar.r = null;
            o9e o9eVar3 = o9eVar2;
            o9e a = cae.h.a(teeVar);
            o9e o9eVar4 = o9eVar3;
            while (a != null) {
                o9e o9eVar5 = a.c;
                a.c = o9eVar4;
                o9eVar4 = a;
                a = o9eVar5;
            }
            while (o9eVar4 != null) {
                Runnable runnable = o9eVar4.a;
                o9eVar = o9eVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof l9e) {
                    l9e l9eVar = (l9e) runnable;
                    teeVar = l9eVar.a;
                    if (teeVar.a == l9eVar) {
                        if (cae.h.f(teeVar, l9eVar, h(l9eVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = o9eVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                o9eVar4 = o9eVar;
            }
            return;
            o9eVar2 = o9eVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            cae.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ny6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        o9e o9eVar;
        o9e o9eVar2 = o9e.d;
        if (executor != null) {
            if (!isDone() && (o9eVar = this.b) != o9eVar2) {
                o9e o9eVar3 = new o9e(runnable, executor);
                do {
                    o9eVar3.c = o9eVar;
                    if (!cae.h.e(this, o9eVar, o9eVar3)) {
                        o9eVar = this.b;
                    } else {
                        return;
                    }
                } while (o9eVar != o9eVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        ild.c("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        k9e k9eVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof l9e;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (cae.f) {
            k9eVar = new k9e(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                k9eVar = k9e.c;
            } else {
                k9eVar = k9e.d;
            }
            Objects.requireNonNull(k9eVar);
        }
        boolean z5 = false;
        while (true) {
            if (cae.h.f(this, obj, k9eVar)) {
                j(this);
                if (!(obj instanceof l9e)) {
                    break;
                }
                zce zceVar = ((l9e) obj).b;
                if (zceVar instanceof tee) {
                    this = (tee) zceVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof l9e)) {
                        break;
                    }
                    z5 = true;
                } else {
                    zceVar.cancel(z);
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
        if (this instanceof tee) {
            Object obj = this.a;
            if (obj instanceof n9e) {
                return ((n9e) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        zce zceVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (zceVar != null) {
            String m = ny6.m("inputFuture=[", zceVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return m + ", remaining delay=[" + delay + " ms]";
                }
            }
            return m;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tee.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof k9e;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tee.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        w9e w9eVar = w9e.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            w9e w9eVar2 = this.c;
            if (w9eVar2 != w9eVar) {
                w9e w9eVar3 = new w9e();
                do {
                    srf srfVar = cae.h;
                    srfVar.c(w9eVar3, w9eVar2);
                    if (srfVar.g(this, w9eVar2, w9eVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(w9eVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    w9eVar2 = this.c;
                } while (w9eVar2 != w9eVar);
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
