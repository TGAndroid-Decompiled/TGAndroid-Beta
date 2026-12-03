package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class b0e extends jvd implements hyd {
    public hyd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof rud)) {
            if (obj instanceof uud) {
                Throwable th = ((uud) obj).a;
                if (th == null) {
                    jvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(uud.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == jvd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((rud) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof sud)) {
            return true;
        }
        return false;
    }

    public static Object h(hyd hydVar) {
        Object obj;
        Throwable d;
        if (hydVar instanceof b0e) {
            Object obj2 = ((b0e) hydVar).a;
            if (obj2 instanceof rud) {
                rud rudVar = (rud) obj2;
                if (rudVar.a) {
                    RuntimeException runtimeException = rudVar.b;
                    obj2 = runtimeException != null ? new rud(false, runtimeException) : rud.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((hydVar instanceof jvd) && (d = ((jvd) hydVar).d()) != null) {
            return new uud(d);
        } else {
            boolean isCancelled = hydVar.isCancelled();
            boolean z = true;
            if ((!jvd.f) & isCancelled) {
                rud rudVar2 = rud.d;
                Objects.requireNonNull(rudVar2);
                return rudVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = hydVar.get();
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
                    return new uud(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new uud(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(hydVar)), e2));
                    }
                    return new rud(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new rud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hydVar)), e3));
                    }
                    return new uud(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new uud(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new rud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hydVar))));
            }
            if (obj == null) {
                return jvd.d;
            }
            return obj;
        }
    }

    public static void j(b0e b0eVar) {
        boolean z;
        vud vudVar;
        vud vudVar2 = null;
        while (true) {
            b0eVar.getClass();
            for (dvd b = jvd.h.b(b0eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hyd hydVar = b0eVar.n;
            boolean z2 = b0eVar.a instanceof rud;
            boolean z3 = true;
            if (hydVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = b0eVar.a;
                hydVar.cancel(((obj instanceof rud) && ((rud) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = b0eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            b0eVar.n = null;
            b0eVar.r = null;
            vud vudVar3 = vudVar2;
            vud a = jvd.h.a(b0eVar);
            vud vudVar4 = vudVar3;
            while (a != null) {
                vud vudVar5 = a.c;
                a.c = vudVar4;
                vudVar4 = a;
                a = vudVar5;
            }
            while (vudVar4 != null) {
                Runnable runnable = vudVar4.a;
                vudVar = vudVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof sud) {
                    sud sudVar = (sud) runnable;
                    b0eVar = sudVar.a;
                    if (b0eVar.a == sudVar) {
                        if (jvd.h.f(b0eVar, sudVar, h(sudVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = vudVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                vudVar4 = vudVar;
            }
            return;
            vudVar2 = vudVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            jvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", en4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        vud vudVar;
        vud vudVar2 = vud.d;
        if (executor != null) {
            if (!isDone() && (vudVar = this.b) != vudVar2) {
                vud vudVar3 = new vud(runnable, executor);
                do {
                    vudVar3.c = vudVar;
                    if (!jvd.h.e(this, vudVar, vudVar3)) {
                        vudVar = this.b;
                    } else {
                        return;
                    }
                } while (vudVar != vudVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        h7d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        rud rudVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof sud;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (jvd.f) {
            rudVar = new rud(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                rudVar = rud.c;
            } else {
                rudVar = rud.d;
            }
            Objects.requireNonNull(rudVar);
        }
        boolean z5 = false;
        while (true) {
            if (jvd.h.f(this, obj, rudVar)) {
                j(this);
                if (!(obj instanceof sud)) {
                    break;
                }
                hyd hydVar = ((sud) obj).b;
                if (hydVar instanceof b0e) {
                    this = (b0e) hydVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof sud)) {
                        break;
                    }
                    z5 = true;
                } else {
                    hydVar.cancel(z);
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
        if (this instanceof b0e) {
            Object obj = this.a;
            if (obj instanceof uud) {
                return ((uud) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        hyd hydVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (hydVar != null) {
            String x = en4.x("inputFuture=[", hydVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof rud;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        dvd dvdVar = dvd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            dvd dvdVar2 = this.c;
            if (dvdVar2 != dvdVar) {
                dvd dvdVar3 = new dvd();
                do {
                    kcf kcfVar = jvd.h;
                    kcfVar.c(dvdVar3, dvdVar2);
                    if (kcfVar.g(this, dvdVar2, dvdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(dvdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    dvdVar2 = this.c;
                } while (dvdVar2 != dvdVar);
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
