package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class m4e extends uzd implements s2e {
    public s2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof czd)) {
            if (obj instanceof fzd) {
                Throwable th = ((fzd) obj).a;
                if (th == null) {
                    uzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(fzd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == uzd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((czd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof dzd)) {
            return true;
        }
        return false;
    }

    public static Object h(s2e s2eVar) {
        Object obj;
        Throwable d;
        if (s2eVar instanceof m4e) {
            Object obj2 = ((m4e) s2eVar).a;
            if (obj2 instanceof czd) {
                czd czdVar = (czd) obj2;
                if (czdVar.a) {
                    RuntimeException runtimeException = czdVar.b;
                    obj2 = runtimeException != null ? new czd(false, runtimeException) : czd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((s2eVar instanceof uzd) && (d = ((uzd) s2eVar).d()) != null) {
            return new fzd(d);
        } else {
            boolean isCancelled = s2eVar.isCancelled();
            boolean z = true;
            if ((!uzd.f) & isCancelled) {
                czd czdVar2 = czd.d;
                Objects.requireNonNull(czdVar2);
                return czdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = s2eVar.get();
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
                    return new fzd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new fzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(s2eVar)), e2));
                    }
                    return new czd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new czd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(s2eVar)), e3));
                    }
                    return new fzd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new fzd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new czd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(s2eVar))));
            }
            if (obj == null) {
                return uzd.d;
            }
            return obj;
        }
    }

    public static void j(m4e m4eVar) {
        boolean z;
        gzd gzdVar;
        gzd gzdVar2 = null;
        while (true) {
            m4eVar.getClass();
            for (ozd b = uzd.h.b(m4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            s2e s2eVar = m4eVar.n;
            boolean z2 = m4eVar.a instanceof czd;
            boolean z3 = true;
            if (s2eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = m4eVar.a;
                s2eVar.cancel(((obj instanceof czd) && ((czd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = m4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            m4eVar.n = null;
            m4eVar.r = null;
            gzd gzdVar3 = gzdVar2;
            gzd a = uzd.h.a(m4eVar);
            gzd gzdVar4 = gzdVar3;
            while (a != null) {
                gzd gzdVar5 = a.c;
                a.c = gzdVar4;
                gzdVar4 = a;
                a = gzdVar5;
            }
            while (gzdVar4 != null) {
                Runnable runnable = gzdVar4.a;
                gzdVar = gzdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof dzd) {
                    dzd dzdVar = (dzd) runnable;
                    m4eVar = dzdVar.a;
                    if (m4eVar.a == dzdVar) {
                        if (uzd.h.f(m4eVar, dzdVar, h(dzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = gzdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                gzdVar4 = gzdVar;
            }
            return;
            gzdVar2 = gzdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            uzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        gzd gzdVar;
        gzd gzdVar2 = gzd.d;
        if (executor != null) {
            if (!isDone() && (gzdVar = this.b) != gzdVar2) {
                gzd gzdVar3 = new gzd(runnable, executor);
                do {
                    gzdVar3.c = gzdVar;
                    if (!uzd.h.e(this, gzdVar, gzdVar3)) {
                        gzdVar = this.b;
                    } else {
                        return;
                    }
                } while (gzdVar != gzdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        zad.f("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        czd czdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof dzd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (uzd.f) {
            czdVar = new czd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                czdVar = czd.c;
            } else {
                czdVar = czd.d;
            }
            Objects.requireNonNull(czdVar);
        }
        boolean z5 = false;
        while (true) {
            if (uzd.h.f(this, obj, czdVar)) {
                j(this);
                if (!(obj instanceof dzd)) {
                    break;
                }
                s2e s2eVar = ((dzd) obj).b;
                if (s2eVar instanceof m4e) {
                    this = (m4e) s2eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof dzd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    s2eVar.cancel(z);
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
        if (this instanceof m4e) {
            Object obj = this.a;
            if (obj instanceof fzd) {
                return ((fzd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        s2e s2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (s2eVar != null) {
            String x = jo4.x("inputFuture=[", s2eVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return x + ", remaining delay=[" + delay + " ms]";
                }
            }
            return x;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m4e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof czd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m4e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        ozd ozdVar = ozd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            ozd ozdVar2 = this.c;
            if (ozdVar2 != ozdVar) {
                ozd ozdVar3 = new ozd();
                do {
                    ahf ahfVar = uzd.h;
                    ahfVar.c(ozdVar3, ozdVar2);
                    if (ahfVar.g(this, ozdVar2, ozdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ozdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ozdVar2 = this.c;
                } while (ozdVar2 != ozdVar);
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
