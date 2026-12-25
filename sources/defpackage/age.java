package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class age extends jbe implements hee {
    public hee n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof rae)) {
            if (obj instanceof uae) {
                Throwable th = ((uae) obj).a;
                if (th == null) {
                    jbe.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(uae.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == jbe.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((rae) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof sae)) {
            return true;
        }
        return false;
    }

    public static Object h(hee heeVar) {
        Object obj;
        Throwable d;
        if (heeVar instanceof age) {
            Object obj2 = ((age) heeVar).a;
            if (obj2 instanceof rae) {
                rae raeVar = (rae) obj2;
                if (raeVar.a) {
                    RuntimeException runtimeException = raeVar.b;
                    obj2 = runtimeException != null ? new rae(false, runtimeException) : rae.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((heeVar instanceof jbe) && (d = ((jbe) heeVar).d()) != null) {
            return new uae(d);
        } else {
            boolean isCancelled = heeVar.isCancelled();
            boolean z = true;
            if ((!jbe.f) & isCancelled) {
                rae raeVar2 = rae.d;
                Objects.requireNonNull(raeVar2);
                return raeVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = heeVar.get();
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
                    return new uae(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new uae(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(heeVar)), e2));
                    }
                    return new rae(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new rae(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(heeVar)), e3));
                    }
                    return new uae(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new uae(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new rae(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(heeVar))));
            }
            if (obj == null) {
                return jbe.d;
            }
            return obj;
        }
    }

    public static void j(age ageVar) {
        boolean z;
        vae vaeVar;
        vae vaeVar2 = null;
        while (true) {
            ageVar.getClass();
            for (dbe b = jbe.h.b(ageVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hee heeVar = ageVar.n;
            boolean z2 = ageVar.a instanceof rae;
            boolean z3 = true;
            if (heeVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = ageVar.a;
                heeVar.cancel(((obj instanceof rae) && ((rae) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = ageVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ageVar.n = null;
            ageVar.r = null;
            vae vaeVar3 = vaeVar2;
            vae a = jbe.h.a(ageVar);
            vae vaeVar4 = vaeVar3;
            while (a != null) {
                vae vaeVar5 = a.c;
                a.c = vaeVar4;
                vaeVar4 = a;
                a = vaeVar5;
            }
            while (vaeVar4 != null) {
                Runnable runnable = vaeVar4.a;
                vaeVar = vaeVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof sae) {
                    sae saeVar = (sae) runnable;
                    ageVar = saeVar.a;
                    if (ageVar.a == saeVar) {
                        if (jbe.h.f(ageVar, saeVar, h(saeVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = vaeVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                vaeVar4 = vaeVar;
            }
            return;
            vaeVar2 = vaeVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            jbe.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        vae vaeVar;
        vae vaeVar2 = vae.d;
        if (executor != null) {
            if (!isDone() && (vaeVar = this.b) != vaeVar2) {
                vae vaeVar3 = new vae(runnable, executor);
                do {
                    vaeVar3.c = vaeVar;
                    if (!jbe.h.e(this, vaeVar, vaeVar3)) {
                        vaeVar = this.b;
                    } else {
                        return;
                    }
                } while (vaeVar != vaeVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        pod.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        rae raeVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof sae;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (jbe.f) {
            raeVar = new rae(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                raeVar = rae.c;
            } else {
                raeVar = rae.d;
            }
            Objects.requireNonNull(raeVar);
        }
        boolean z5 = false;
        while (true) {
            if (jbe.h.f(this, obj, raeVar)) {
                j(this);
                if (!(obj instanceof sae)) {
                    break;
                }
                hee heeVar = ((sae) obj).b;
                if (heeVar instanceof age) {
                    this = (age) heeVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof sae)) {
                        break;
                    }
                    z5 = true;
                } else {
                    heeVar.cancel(z);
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
        if (this instanceof age) {
            Object obj = this.a;
            if (obj instanceof uae) {
                return ((uae) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        hee heeVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (heeVar != null) {
            String n = jz6.n("inputFuture=[", heeVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.age.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof rae;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.age.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        dbe dbeVar = dbe.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            dbe dbeVar2 = this.c;
            if (dbeVar2 != dbeVar) {
                dbe dbeVar3 = new dbe();
                do {
                    ysf ysfVar = jbe.h;
                    ysfVar.c(dbeVar3, dbeVar2);
                    if (ysfVar.g(this, dbeVar2, dbeVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(dbeVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    dbeVar2 = this.c;
                } while (dbeVar2 != dbeVar);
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
