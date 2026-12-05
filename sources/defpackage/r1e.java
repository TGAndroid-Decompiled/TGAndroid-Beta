package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class r1e extends zwd implements xzd {
    public xzd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof hwd)) {
            if (obj instanceof kwd) {
                Throwable th = ((kwd) obj).a;
                if (th == null) {
                    zwd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(kwd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == zwd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((hwd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof iwd)) {
            return true;
        }
        return false;
    }

    public static Object h(xzd xzdVar) {
        Object obj;
        Throwable d;
        if (xzdVar instanceof r1e) {
            Object obj2 = ((r1e) xzdVar).a;
            if (obj2 instanceof hwd) {
                hwd hwdVar = (hwd) obj2;
                if (hwdVar.a) {
                    RuntimeException runtimeException = hwdVar.b;
                    obj2 = runtimeException != null ? new hwd(false, runtimeException) : hwd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((xzdVar instanceof zwd) && (d = ((zwd) xzdVar).d()) != null) {
            return new kwd(d);
        } else {
            boolean isCancelled = xzdVar.isCancelled();
            boolean z = true;
            if ((!zwd.f) & isCancelled) {
                hwd hwdVar2 = hwd.d;
                Objects.requireNonNull(hwdVar2);
                return hwdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = xzdVar.get();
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
                    return new kwd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new kwd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(xzdVar)), e2));
                    }
                    return new hwd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new hwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xzdVar)), e3));
                    }
                    return new kwd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new kwd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new hwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xzdVar))));
            }
            if (obj == null) {
                return zwd.d;
            }
            return obj;
        }
    }

    public static void j(r1e r1eVar) {
        boolean z;
        lwd lwdVar;
        lwd lwdVar2 = null;
        while (true) {
            r1eVar.getClass();
            for (twd b = zwd.h.b(r1eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            xzd xzdVar = r1eVar.n;
            boolean z2 = r1eVar.a instanceof hwd;
            boolean z3 = true;
            if (xzdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = r1eVar.a;
                xzdVar.cancel(((obj instanceof hwd) && ((hwd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = r1eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            r1eVar.n = null;
            r1eVar.r = null;
            lwd lwdVar3 = lwdVar2;
            lwd a = zwd.h.a(r1eVar);
            lwd lwdVar4 = lwdVar3;
            while (a != null) {
                lwd lwdVar5 = a.c;
                a.c = lwdVar4;
                lwdVar4 = a;
                a = lwdVar5;
            }
            while (lwdVar4 != null) {
                Runnable runnable = lwdVar4.a;
                lwdVar = lwdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof iwd) {
                    iwd iwdVar = (iwd) runnable;
                    r1eVar = iwdVar.a;
                    if (r1eVar.a == iwdVar) {
                        if (zwd.h.f(r1eVar, iwdVar, h(iwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lwdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                lwdVar4 = lwdVar;
            }
            return;
            lwdVar2 = lwdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zwd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", tg4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        lwd lwdVar;
        lwd lwdVar2 = lwd.d;
        if (executor != null) {
            if (!isDone() && (lwdVar = this.b) != lwdVar2) {
                lwd lwdVar3 = new lwd(runnable, executor);
                do {
                    lwdVar3.c = lwdVar;
                    if (!zwd.h.e(this, lwdVar, lwdVar3)) {
                        lwdVar = this.b;
                    } else {
                        return;
                    }
                } while (lwdVar != lwdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        b8d.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        hwd hwdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof iwd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (zwd.f) {
            hwdVar = new hwd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                hwdVar = hwd.c;
            } else {
                hwdVar = hwd.d;
            }
            Objects.requireNonNull(hwdVar);
        }
        boolean z5 = false;
        while (true) {
            if (zwd.h.f(this, obj, hwdVar)) {
                j(this);
                if (!(obj instanceof iwd)) {
                    break;
                }
                xzd xzdVar = ((iwd) obj).b;
                if (xzdVar instanceof r1e) {
                    this = (r1e) xzdVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof iwd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    xzdVar.cancel(z);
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
        if (this instanceof r1e) {
            Object obj = this.a;
            if (obj instanceof kwd) {
                return ((kwd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        xzd xzdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (xzdVar != null) {
            String o = wx6.o("inputFuture=[", xzdVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof hwd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        twd twdVar = twd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            twd twdVar2 = this.c;
            if (twdVar2 != twdVar) {
                twd twdVar3 = new twd();
                do {
                    def defVar = zwd.h;
                    defVar.c(twdVar3, twdVar2);
                    if (defVar.g(this, twdVar2, twdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(twdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    twdVar2 = this.c;
                } while (twdVar2 != twdVar);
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
