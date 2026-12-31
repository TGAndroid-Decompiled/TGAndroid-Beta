package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public class gii implements l0h {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(gii.class.getName());
    public static final cji f;
    public static final Object h;
    public volatile Object a;
    public volatile pph b;
    public volatile gdi c;

    static {
        a0i a0iVar;
        try {
            th = null;
            a0iVar = new a0i(AtomicReferenceFieldUpdater.newUpdater(gdi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gdi.class, gdi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gii.class, gdi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(gii.class, pph.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gii.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            a0iVar = new Object();
        }
        Throwable th2 = th;
        f = a0iVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(gii giiVar) {
        gdi gdiVar;
        cji cjiVar;
        pph pphVar;
        pph pphVar2;
        pph pphVar3;
        do {
            gdiVar = giiVar.c;
            cjiVar = f;
        } while (!cjiVar.e(giiVar, gdiVar, gdi.c));
        while (true) {
            pphVar = null;
            if (gdiVar == null) {
                break;
            }
            Thread thread = gdiVar.a;
            if (thread != null) {
                gdiVar.a = null;
                LockSupport.unpark(thread);
            }
            gdiVar = gdiVar.b;
        }
        do {
            pphVar2 = giiVar.b;
        } while (!cjiVar.c(giiVar, pphVar2, pph.d));
        while (true) {
            pphVar3 = pphVar;
            pphVar = pphVar2;
            if (pphVar == null) {
                break;
            }
            pphVar2 = pphVar.c;
            pphVar.c = pphVar3;
        }
        while (pphVar3 != null) {
            Runnable runnable = pphVar3.a;
            pph pphVar4 = pphVar3.c;
            f(runnable, pphVar3.b);
            pphVar3 = pphVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", zo6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof u6h)) {
            if (!(obj instanceof ljh)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((ljh) obj).a);
        }
        CancellationException cancellationException = ((u6h) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return qp8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        pph pphVar = this.b;
        pph pphVar2 = pph.d;
        if (pphVar != pphVar2) {
            pph pphVar3 = new pph(runnable, executor);
            do {
                pphVar3.c = pphVar;
                if (f.c(this, pphVar, pphVar3)) {
                    return;
                }
                pphVar = this.b;
            } while (pphVar != pphVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        u6h u6hVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                u6hVar = new u6h(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                u6hVar = u6h.b;
            } else {
                u6hVar = u6h.c;
            }
            if (f.d(this, obj, u6hVar)) {
                d(this);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        String valueOf;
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
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(obj);
        }
        sb.append(valueOf);
        sb.append("]");
    }

    public final void g(gdi gdiVar) {
        gdiVar.a = null;
        while (true) {
            gdi gdiVar2 = this.c;
            if (gdiVar2 != gdi.c) {
                gdi gdiVar3 = null;
                while (gdiVar2 != null) {
                    gdi gdiVar4 = gdiVar2.b;
                    if (gdiVar2.a != null) {
                        gdiVar3 = gdiVar2;
                    } else if (gdiVar3 != null) {
                        gdiVar3.b = gdiVar4;
                        if (gdiVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, gdiVar2, gdiVar4)) {
                    }
                    gdiVar2 = gdiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.a;
            if (obj != null) {
                return h(obj);
            }
            if (nanos > 0) {
                j2 = System.nanoTime() + nanos;
            } else {
                j2 = 0;
            }
            if (nanos >= 1000) {
                gdi gdiVar = this.c;
                gdi gdiVar2 = gdi.c;
                if (gdiVar != gdiVar2) {
                    gdi gdiVar3 = new gdi();
                    do {
                        cji cjiVar = f;
                        cjiVar.a(gdiVar3, gdiVar);
                        if (cjiVar.e(this, gdiVar, gdiVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(gdiVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(gdiVar3);
                        } else {
                            gdiVar = this.c;
                        }
                    } while (gdiVar != gdiVar2);
                    return h(this.a);
                }
                return h(this.a);
            }
            while (nanos > 0) {
                Object obj3 = this.a;
                if (obj3 != null) {
                    return h(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = j2 - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String giiVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j3 = -nanos;
                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit.toNanos(convert);
                int i = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                boolean z = true;
                if (i != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (i > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = qp8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zo6.o(str, " for ", giiVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof u6h;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof u6h) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = a();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                qp8.A("PENDING, info=[", concat, "]", sb);
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            gdi gdiVar = this.c;
            gdi gdiVar2 = gdi.c;
            if (gdiVar != gdiVar2) {
                gdi gdiVar3 = new gdi();
                do {
                    cji cjiVar = f;
                    cjiVar.a(gdiVar3, gdiVar);
                    if (cjiVar.e(this, gdiVar, gdiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(gdiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    gdiVar = this.c;
                } while (gdiVar != gdiVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
