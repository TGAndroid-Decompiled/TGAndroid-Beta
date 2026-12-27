package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class p0g extends zvf implements wyf {
    public wyf n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof hvf)) {
            if (obj instanceof kvf) {
                Throwable th = ((kvf) obj).a;
                if (th == null) {
                    zvf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(kvf.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == zvf.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((hvf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof ivf)) {
            return true;
        }
        return false;
    }

    public static Object h(wyf wyfVar) {
        Object obj;
        Throwable d;
        if (wyfVar instanceof p0g) {
            Object obj2 = ((p0g) wyfVar).a;
            if (obj2 instanceof hvf) {
                hvf hvfVar = (hvf) obj2;
                if (hvfVar.a) {
                    RuntimeException runtimeException = hvfVar.b;
                    obj2 = runtimeException != null ? new hvf(false, runtimeException) : hvf.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((wyfVar instanceof zvf) && (d = ((zvf) wyfVar).d()) != null) {
            return new kvf(d);
        } else {
            boolean isCancelled = wyfVar.isCancelled();
            boolean z = true;
            if ((!zvf.f) & isCancelled) {
                hvf hvfVar2 = hvf.d;
                Objects.requireNonNull(hvfVar2);
                return hvfVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = wyfVar.get();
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
                    return new kvf(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new kvf(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(wyfVar)), e2));
                    }
                    return new hvf(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new hvf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(wyfVar)), e3));
                    }
                    return new kvf(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new kvf(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new hvf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(wyfVar))));
            }
            if (obj == null) {
                return zvf.d;
            }
            return obj;
        }
    }

    public static void j(p0g p0gVar) {
        boolean z;
        lvf lvfVar;
        lvf lvfVar2 = null;
        while (true) {
            p0gVar.getClass();
            for (tvf b = zvf.h.b(p0gVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            wyf wyfVar = p0gVar.n;
            boolean z2 = p0gVar.a instanceof hvf;
            boolean z3 = true;
            if (wyfVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = p0gVar.a;
                wyfVar.cancel(((obj instanceof hvf) && ((hvf) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = p0gVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            p0gVar.n = null;
            p0gVar.r = null;
            lvf lvfVar3 = lvfVar2;
            lvf a = zvf.h.a(p0gVar);
            lvf lvfVar4 = lvfVar3;
            while (a != null) {
                lvf lvfVar5 = a.c;
                a.c = lvfVar4;
                lvfVar4 = a;
                a = lvfVar5;
            }
            while (lvfVar4 != null) {
                Runnable runnable = lvfVar4.a;
                lvfVar = lvfVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ivf) {
                    ivf ivfVar = (ivf) runnable;
                    p0gVar = ivfVar.a;
                    if (p0gVar.a == ivfVar) {
                        if (zvf.h.f(p0gVar, ivfVar, h(ivfVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lvfVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                lvfVar4 = lvfVar;
            }
            return;
            lvfVar2 = lvfVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zvf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        lvf lvfVar;
        lvf lvfVar2 = lvf.d;
        if (executor != null) {
            if (!isDone() && (lvfVar = this.b) != lvfVar2) {
                lvf lvfVar3 = new lvf(runnable, executor);
                do {
                    lvfVar3.c = lvfVar;
                    if (!zvf.h.e(this, lvfVar, lvfVar3)) {
                        lvfVar = this.b;
                    } else {
                        return;
                    }
                } while (lvfVar != lvfVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        yaf.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        hvf hvfVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof ivf;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (zvf.f) {
            hvfVar = new hvf(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                hvfVar = hvf.c;
            } else {
                hvfVar = hvf.d;
            }
            Objects.requireNonNull(hvfVar);
        }
        boolean z5 = false;
        while (true) {
            if (zvf.h.f(this, obj, hvfVar)) {
                j(this);
                if (!(obj instanceof ivf)) {
                    break;
                }
                wyf wyfVar = ((ivf) obj).b;
                if (wyfVar instanceof p0g) {
                    this = (p0g) wyfVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof ivf)) {
                        break;
                    }
                    z5 = true;
                } else {
                    wyfVar.cancel(z);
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
        if (this instanceof p0g) {
            Object obj = this.a;
            if (obj instanceof kvf) {
                return ((kvf) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        wyf wyfVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (wyfVar != null) {
            String n = qz6.n("inputFuture=[", wyfVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return n + ", remaining delay=[" + delay + " ms]";
                }
            }
            return n;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0g.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof hvf;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p0g.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        tvf tvfVar = tvf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            tvf tvfVar2 = this.c;
            if (tvfVar2 != tvfVar) {
                tvf tvfVar3 = new tvf();
                do {
                    qdh qdhVar = zvf.h;
                    qdhVar.c(tvfVar3, tvfVar2);
                    if (qdhVar.g(this, tvfVar2, tvfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(tvfVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    tvfVar2 = this.c;
                } while (tvfVar2 != tvfVar);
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
