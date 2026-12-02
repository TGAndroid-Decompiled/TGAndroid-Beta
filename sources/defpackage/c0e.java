package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class c0e extends kvd implements iyd {
    public iyd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof sud)) {
            if (obj instanceof vud) {
                Throwable th = ((vud) obj).a;
                if (th == null) {
                    kvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(vud.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == kvd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((sud) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof tud)) {
            return true;
        }
        return false;
    }

    public static Object h(iyd iydVar) {
        Object obj;
        Throwable d;
        if (iydVar instanceof c0e) {
            Object obj2 = ((c0e) iydVar).a;
            if (obj2 instanceof sud) {
                sud sudVar = (sud) obj2;
                if (sudVar.a) {
                    RuntimeException runtimeException = sudVar.b;
                    obj2 = runtimeException != null ? new sud(false, runtimeException) : sud.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((iydVar instanceof kvd) && (d = ((kvd) iydVar).d()) != null) {
            return new vud(d);
        } else {
            boolean isCancelled = iydVar.isCancelled();
            boolean z = true;
            if ((!kvd.f) & isCancelled) {
                sud sudVar2 = sud.d;
                Objects.requireNonNull(sudVar2);
                return sudVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = iydVar.get();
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
                    return new vud(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new vud(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(iydVar)), e2));
                    }
                    return new sud(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new sud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(iydVar)), e3));
                    }
                    return new vud(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new vud(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new sud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(iydVar))));
            }
            if (obj == null) {
                return kvd.d;
            }
            return obj;
        }
    }

    public static void j(c0e c0eVar) {
        boolean z;
        wud wudVar;
        wud wudVar2 = null;
        while (true) {
            c0eVar.getClass();
            for (evd b = kvd.h.b(c0eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            iyd iydVar = c0eVar.n;
            boolean z2 = c0eVar.a instanceof sud;
            boolean z3 = true;
            if (iydVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = c0eVar.a;
                iydVar.cancel(((obj instanceof sud) && ((sud) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = c0eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c0eVar.n = null;
            c0eVar.r = null;
            wud wudVar3 = wudVar2;
            wud a = kvd.h.a(c0eVar);
            wud wudVar4 = wudVar3;
            while (a != null) {
                wud wudVar5 = a.c;
                a.c = wudVar4;
                wudVar4 = a;
                a = wudVar5;
            }
            while (wudVar4 != null) {
                Runnable runnable = wudVar4.a;
                wudVar = wudVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof tud) {
                    tud tudVar = (tud) runnable;
                    c0eVar = tudVar.a;
                    if (c0eVar.a == tudVar) {
                        if (kvd.h.f(c0eVar, tudVar, h(tudVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = wudVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                wudVar4 = wudVar;
            }
            return;
            wudVar2 = wudVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        wud wudVar;
        wud wudVar2 = wud.d;
        if (executor != null) {
            if (!isDone() && (wudVar = this.b) != wudVar2) {
                wud wudVar3 = new wud(runnable, executor);
                do {
                    wudVar3.c = wudVar;
                    if (!kvd.h.e(this, wudVar, wudVar3)) {
                        wudVar = this.b;
                    } else {
                        return;
                    }
                } while (wudVar != wudVar2);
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
        sud sudVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof tud;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (kvd.f) {
            sudVar = new sud(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                sudVar = sud.c;
            } else {
                sudVar = sud.d;
            }
            Objects.requireNonNull(sudVar);
        }
        boolean z5 = false;
        while (true) {
            if (kvd.h.f(this, obj, sudVar)) {
                j(this);
                if (!(obj instanceof tud)) {
                    break;
                }
                iyd iydVar = ((tud) obj).b;
                if (iydVar instanceof c0e) {
                    this = (c0e) iydVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof tud)) {
                        break;
                    }
                    z5 = true;
                } else {
                    iydVar.cancel(z);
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
        if (this instanceof c0e) {
            Object obj = this.a;
            if (obj instanceof vud) {
                return ((vud) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        iyd iydVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (iydVar != null) {
            String y = jg4.y("inputFuture=[", iydVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return y + ", remaining delay=[" + delay + " ms]";
                }
            }
            return y;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof sud;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        evd evdVar = evd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            evd evdVar2 = this.c;
            if (evdVar2 != evdVar) {
                evd evdVar3 = new evd();
                do {
                    lcf lcfVar = kvd.h;
                    lcfVar.c(evdVar3, evdVar2);
                    if (lcfVar.g(this, evdVar2, evdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(evdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    evdVar2 = this.c;
                } while (evdVar2 != evdVar);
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
