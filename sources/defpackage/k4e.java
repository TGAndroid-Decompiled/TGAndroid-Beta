package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class k4e extends szd implements q2e {
    public q2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof azd)) {
            if (obj instanceof dzd) {
                Throwable th = ((dzd) obj).a;
                if (th == null) {
                    szd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(dzd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == szd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((azd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof bzd)) {
            return true;
        }
        return false;
    }

    public static Object h(q2e q2eVar) {
        Object obj;
        Throwable d;
        if (q2eVar instanceof k4e) {
            Object obj2 = ((k4e) q2eVar).a;
            if (obj2 instanceof azd) {
                azd azdVar = (azd) obj2;
                if (azdVar.a) {
                    RuntimeException runtimeException = azdVar.b;
                    obj2 = runtimeException != null ? new azd(false, runtimeException) : azd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((q2eVar instanceof szd) && (d = ((szd) q2eVar).d()) != null) {
            return new dzd(d);
        } else {
            boolean isCancelled = q2eVar.isCancelled();
            boolean z = true;
            if ((!szd.f) & isCancelled) {
                azd azdVar2 = azd.d;
                Objects.requireNonNull(azdVar2);
                return azdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = q2eVar.get();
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
                    return new dzd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new dzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(q2eVar)), e2));
                    }
                    return new azd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new azd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q2eVar)), e3));
                    }
                    return new dzd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new dzd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new azd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q2eVar))));
            }
            if (obj == null) {
                return szd.d;
            }
            return obj;
        }
    }

    public static void j(k4e k4eVar) {
        boolean z;
        ezd ezdVar;
        ezd ezdVar2 = null;
        while (true) {
            k4eVar.getClass();
            for (mzd b = szd.h.b(k4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            q2e q2eVar = k4eVar.n;
            boolean z2 = k4eVar.a instanceof azd;
            boolean z3 = true;
            if (q2eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = k4eVar.a;
                q2eVar.cancel(((obj instanceof azd) && ((azd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = k4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            k4eVar.n = null;
            k4eVar.r = null;
            ezd ezdVar3 = ezdVar2;
            ezd a = szd.h.a(k4eVar);
            ezd ezdVar4 = ezdVar3;
            while (a != null) {
                ezd ezdVar5 = a.c;
                a.c = ezdVar4;
                ezdVar4 = a;
                a = ezdVar5;
            }
            while (ezdVar4 != null) {
                Runnable runnable = ezdVar4.a;
                ezdVar = ezdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof bzd) {
                    bzd bzdVar = (bzd) runnable;
                    k4eVar = bzdVar.a;
                    if (k4eVar.a == bzdVar) {
                        if (szd.h.f(k4eVar, bzdVar, h(bzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ezdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ezdVar4 = ezdVar;
            }
            return;
            ezdVar2 = ezdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            szd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", io4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        ezd ezdVar;
        ezd ezdVar2 = ezd.d;
        if (executor != null) {
            if (!isDone() && (ezdVar = this.b) != ezdVar2) {
                ezd ezdVar3 = new ezd(runnable, executor);
                do {
                    ezdVar3.c = ezdVar;
                    if (!szd.h.e(this, ezdVar, ezdVar3)) {
                        ezdVar = this.b;
                    } else {
                        return;
                    }
                } while (ezdVar != ezdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        xad.f("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        azd azdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof bzd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (szd.f) {
            azdVar = new azd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                azdVar = azd.c;
            } else {
                azdVar = azd.d;
            }
            Objects.requireNonNull(azdVar);
        }
        boolean z5 = false;
        while (true) {
            if (szd.h.f(this, obj, azdVar)) {
                j(this);
                if (!(obj instanceof bzd)) {
                    break;
                }
                q2e q2eVar = ((bzd) obj).b;
                if (q2eVar instanceof k4e) {
                    this = (k4e) q2eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof bzd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    q2eVar.cancel(z);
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
        if (this instanceof k4e) {
            Object obj = this.a;
            if (obj instanceof dzd) {
                return ((dzd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        q2e q2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (q2eVar != null) {
            String x = io4.x("inputFuture=[", q2eVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof azd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        mzd mzdVar = mzd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            mzd mzdVar2 = this.c;
            if (mzdVar2 != mzdVar) {
                mzd mzdVar3 = new mzd();
                do {
                    ygf ygfVar = szd.h;
                    ygfVar.c(mzdVar3, mzdVar2);
                    if (ygfVar.g(this, mzdVar2, mzdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(mzdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    mzdVar2 = this.c;
                } while (mzdVar2 != mzdVar);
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
