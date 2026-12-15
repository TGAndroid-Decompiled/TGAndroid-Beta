package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class o4e extends wzd implements u2e {
    public u2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ezd)) {
            if (obj instanceof hzd) {
                Throwable th = ((hzd) obj).a;
                if (th == null) {
                    wzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(hzd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == wzd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ezd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof fzd)) {
            return true;
        }
        return false;
    }

    public static Object h(u2e u2eVar) {
        Object obj;
        Throwable d;
        if (u2eVar instanceof o4e) {
            Object obj2 = ((o4e) u2eVar).a;
            if (obj2 instanceof ezd) {
                ezd ezdVar = (ezd) obj2;
                if (ezdVar.a) {
                    RuntimeException runtimeException = ezdVar.b;
                    obj2 = runtimeException != null ? new ezd(false, runtimeException) : ezd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((u2eVar instanceof wzd) && (d = ((wzd) u2eVar).d()) != null) {
            return new hzd(d);
        } else {
            boolean isCancelled = u2eVar.isCancelled();
            boolean z = true;
            if ((!wzd.f) & isCancelled) {
                ezd ezdVar2 = ezd.d;
                Objects.requireNonNull(ezdVar2);
                return ezdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = u2eVar.get();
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
                    return new hzd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new hzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(u2eVar)), e2));
                    }
                    return new ezd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ezd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u2eVar)), e3));
                    }
                    return new hzd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new hzd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ezd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u2eVar))));
            }
            if (obj == null) {
                return wzd.d;
            }
            return obj;
        }
    }

    public static void j(o4e o4eVar) {
        boolean z;
        izd izdVar;
        izd izdVar2 = null;
        while (true) {
            o4eVar.getClass();
            for (qzd b = wzd.h.b(o4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            u2e u2eVar = o4eVar.n;
            boolean z2 = o4eVar.a instanceof ezd;
            boolean z3 = true;
            if (u2eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = o4eVar.a;
                u2eVar.cancel(((obj instanceof ezd) && ((ezd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = o4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            o4eVar.n = null;
            o4eVar.r = null;
            izd izdVar3 = izdVar2;
            izd a = wzd.h.a(o4eVar);
            izd izdVar4 = izdVar3;
            while (a != null) {
                izd izdVar5 = a.c;
                a.c = izdVar4;
                izdVar4 = a;
                a = izdVar5;
            }
            while (izdVar4 != null) {
                Runnable runnable = izdVar4.a;
                izdVar = izdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof fzd) {
                    fzd fzdVar = (fzd) runnable;
                    o4eVar = fzdVar.a;
                    if (o4eVar.a == fzdVar) {
                        if (wzd.h.f(o4eVar, fzdVar, h(fzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = izdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                izdVar4 = izdVar;
            }
            return;
            izdVar2 = izdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            wzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        izd izdVar;
        izd izdVar2 = izd.d;
        if (executor != null) {
            if (!isDone() && (izdVar = this.b) != izdVar2) {
                izd izdVar3 = new izd(runnable, executor);
                do {
                    izdVar3.c = izdVar;
                    if (!wzd.h.e(this, izdVar, izdVar3)) {
                        izdVar = this.b;
                    } else {
                        return;
                    }
                } while (izdVar != izdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        bbd.f("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ezd ezdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof fzd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (wzd.f) {
            ezdVar = new ezd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                ezdVar = ezd.c;
            } else {
                ezdVar = ezd.d;
            }
            Objects.requireNonNull(ezdVar);
        }
        boolean z5 = false;
        while (true) {
            if (wzd.h.f(this, obj, ezdVar)) {
                j(this);
                if (!(obj instanceof fzd)) {
                    break;
                }
                u2e u2eVar = ((fzd) obj).b;
                if (u2eVar instanceof o4e) {
                    this = (o4e) u2eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof fzd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    u2eVar.cancel(z);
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
        if (this instanceof o4e) {
            Object obj = this.a;
            if (obj instanceof hzd) {
                return ((hzd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        u2e u2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (u2eVar != null) {
            String x = jo4.x("inputFuture=[", u2eVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ezd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        qzd qzdVar = qzd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            qzd qzdVar2 = this.c;
            if (qzdVar2 != qzdVar) {
                qzd qzdVar3 = new qzd();
                do {
                    chf chfVar = wzd.h;
                    chfVar.c(qzdVar3, qzdVar2);
                    if (chfVar.g(this, qzdVar2, qzdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(qzdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    qzdVar2 = this.c;
                } while (qzdVar2 != qzdVar);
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
