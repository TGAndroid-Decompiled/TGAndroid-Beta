package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class jhe extends rce implements qfe {
    public qfe n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof zbe)) {
            if (obj instanceof cce) {
                Throwable th = ((cce) obj).a;
                if (th == null) {
                    rce.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(cce.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == rce.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((zbe) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof ace)) {
            return true;
        }
        return false;
    }

    public static Object h(qfe qfeVar) {
        Object obj;
        Throwable d;
        if (qfeVar instanceof jhe) {
            Object obj2 = ((jhe) qfeVar).a;
            if (obj2 instanceof zbe) {
                zbe zbeVar = (zbe) obj2;
                if (zbeVar.a) {
                    RuntimeException runtimeException = zbeVar.b;
                    obj2 = runtimeException != null ? new zbe(false, runtimeException) : zbe.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((qfeVar instanceof rce) && (d = ((rce) qfeVar).d()) != null) {
            return new cce(d);
        } else {
            boolean isCancelled = qfeVar.isCancelled();
            boolean z = true;
            if ((!rce.f) & isCancelled) {
                zbe zbeVar2 = zbe.d;
                Objects.requireNonNull(zbeVar2);
                return zbeVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = qfeVar.get();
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
                    return new cce(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new cce(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(qfeVar)), e2));
                    }
                    return new zbe(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new zbe(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(qfeVar)), e3));
                    }
                    return new cce(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new cce(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new zbe(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(qfeVar))));
            }
            if (obj == null) {
                return rce.d;
            }
            return obj;
        }
    }

    public static void j(jhe jheVar) {
        boolean z;
        dce dceVar;
        dce dceVar2 = null;
        while (true) {
            jheVar.getClass();
            for (lce b = rce.h.b(jheVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            qfe qfeVar = jheVar.n;
            boolean z2 = jheVar.a instanceof zbe;
            boolean z3 = true;
            if (qfeVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = jheVar.a;
                qfeVar.cancel(((obj instanceof zbe) && ((zbe) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = jheVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            jheVar.n = null;
            jheVar.r = null;
            dce dceVar3 = dceVar2;
            dce a = rce.h.a(jheVar);
            dce dceVar4 = dceVar3;
            while (a != null) {
                dce dceVar5 = a.c;
                a.c = dceVar4;
                dceVar4 = a;
                a = dceVar5;
            }
            while (dceVar4 != null) {
                Runnable runnable = dceVar4.a;
                dceVar = dceVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ace) {
                    ace aceVar = (ace) runnable;
                    jheVar = aceVar.a;
                    if (jheVar.a == aceVar) {
                        if (rce.h.f(jheVar, aceVar, h(aceVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dceVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                dceVar4 = dceVar;
            }
            return;
            dceVar2 = dceVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            rce.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", yz6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        dce dceVar;
        dce dceVar2 = dce.d;
        if (executor != null) {
            if (!isDone() && (dceVar = this.b) != dceVar2) {
                dce dceVar3 = new dce(runnable, executor);
                do {
                    dceVar3.c = dceVar;
                    if (!rce.h.e(this, dceVar, dceVar3)) {
                        dceVar = this.b;
                    } else {
                        return;
                    }
                } while (dceVar != dceVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        uod.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        zbe zbeVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof ace;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (rce.f) {
            zbeVar = new zbe(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                zbeVar = zbe.c;
            } else {
                zbeVar = zbe.d;
            }
            Objects.requireNonNull(zbeVar);
        }
        boolean z5 = false;
        while (true) {
            if (rce.h.f(this, obj, zbeVar)) {
                j(this);
                if (!(obj instanceof ace)) {
                    break;
                }
                qfe qfeVar = ((ace) obj).b;
                if (qfeVar instanceof jhe) {
                    this = (jhe) qfeVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof ace)) {
                        break;
                    }
                    z5 = true;
                } else {
                    qfeVar.cancel(z);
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
        if (this instanceof jhe) {
            Object obj = this.a;
            if (obj instanceof cce) {
                return ((cce) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        qfe qfeVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (qfeVar != null) {
            String m = yz6.m("inputFuture=[", qfeVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhe.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof zbe;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhe.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        lce lceVar = lce.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            lce lceVar2 = this.c;
            if (lceVar2 != lceVar) {
                lce lceVar3 = new lce();
                do {
                    fuf fufVar = rce.h;
                    fufVar.c(lceVar3, lceVar2);
                    if (fufVar.g(this, lceVar2, lceVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(lceVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    lceVar2 = this.c;
                } while (lceVar2 != lceVar);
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
