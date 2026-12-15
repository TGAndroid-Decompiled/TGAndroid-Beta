package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class a4e extends izd implements g2e {
    public g2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof qyd)) {
            if (obj instanceof tyd) {
                Throwable th = ((tyd) obj).a;
                if (th == null) {
                    izd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(tyd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == izd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((qyd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof ryd)) {
            return true;
        }
        return false;
    }

    public static Object h(g2e g2eVar) {
        Object obj;
        Throwable d;
        if (g2eVar instanceof a4e) {
            Object obj2 = ((a4e) g2eVar).a;
            if (obj2 instanceof qyd) {
                qyd qydVar = (qyd) obj2;
                if (qydVar.a) {
                    RuntimeException runtimeException = qydVar.b;
                    obj2 = runtimeException != null ? new qyd(false, runtimeException) : qyd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((g2eVar instanceof izd) && (d = ((izd) g2eVar).d()) != null) {
            return new tyd(d);
        } else {
            boolean isCancelled = g2eVar.isCancelled();
            boolean z = true;
            if ((!izd.f) & isCancelled) {
                qyd qydVar2 = qyd.d;
                Objects.requireNonNull(qydVar2);
                return qydVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = g2eVar.get();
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
                    return new tyd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new tyd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(g2eVar)), e2));
                    }
                    return new qyd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new qyd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(g2eVar)), e3));
                    }
                    return new tyd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new tyd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new qyd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(g2eVar))));
            }
            if (obj == null) {
                return izd.d;
            }
            return obj;
        }
    }

    public static void j(a4e a4eVar) {
        boolean z;
        uyd uydVar;
        uyd uydVar2 = null;
        while (true) {
            a4eVar.getClass();
            for (czd b = izd.h.b(a4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            g2e g2eVar = a4eVar.n;
            boolean z2 = a4eVar.a instanceof qyd;
            boolean z3 = true;
            if (g2eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = a4eVar.a;
                g2eVar.cancel(((obj instanceof qyd) && ((qyd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = a4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            a4eVar.n = null;
            a4eVar.r = null;
            uyd uydVar3 = uydVar2;
            uyd a = izd.h.a(a4eVar);
            uyd uydVar4 = uydVar3;
            while (a != null) {
                uyd uydVar5 = a.c;
                a.c = uydVar4;
                uydVar4 = a;
                a = uydVar5;
            }
            while (uydVar4 != null) {
                Runnable runnable = uydVar4.a;
                uydVar = uydVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ryd) {
                    ryd rydVar = (ryd) runnable;
                    a4eVar = rydVar.a;
                    if (a4eVar.a == rydVar) {
                        if (izd.h.f(a4eVar, rydVar, h(rydVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = uydVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                uydVar4 = uydVar;
            }
            return;
            uydVar2 = uydVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            izd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", go4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        uyd uydVar;
        uyd uydVar2 = uyd.d;
        if (executor != null) {
            if (!isDone() && (uydVar = this.b) != uydVar2) {
                uyd uydVar3 = new uyd(runnable, executor);
                do {
                    uydVar3.c = uydVar;
                    if (!izd.h.e(this, uydVar, uydVar3)) {
                        uydVar = this.b;
                    } else {
                        return;
                    }
                } while (uydVar != uydVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        oad.f("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        qyd qydVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof ryd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (izd.f) {
            qydVar = new qyd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                qydVar = qyd.c;
            } else {
                qydVar = qyd.d;
            }
            Objects.requireNonNull(qydVar);
        }
        boolean z5 = false;
        while (true) {
            if (izd.h.f(this, obj, qydVar)) {
                j(this);
                if (!(obj instanceof ryd)) {
                    break;
                }
                g2e g2eVar = ((ryd) obj).b;
                if (g2eVar instanceof a4e) {
                    this = (a4e) g2eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof ryd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    g2eVar.cancel(z);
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
        if (this instanceof a4e) {
            Object obj = this.a;
            if (obj instanceof tyd) {
                return ((tyd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        g2e g2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (g2eVar != null) {
            String x = go4.x("inputFuture=[", g2eVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof qyd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        czd czdVar = czd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            czd czdVar2 = this.c;
            if (czdVar2 != czdVar) {
                czd czdVar3 = new czd();
                do {
                    ogf ogfVar = izd.h;
                    ogfVar.c(czdVar3, czdVar2);
                    if (ogfVar.g(this, czdVar2, czdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(czdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    czdVar2 = this.c;
                } while (czdVar2 != czdVar);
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
