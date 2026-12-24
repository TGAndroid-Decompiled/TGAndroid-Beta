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
public class mxf implements qfe {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(mxf.class.getName());
    public static final luf f;
    public static final Object h;
    public volatile Object a;
    public volatile u4f b;
    public volatile lsf c;

    static {
        fff fffVar;
        try {
            th = null;
            fffVar = new fff(AtomicReferenceFieldUpdater.newUpdater(lsf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lsf.class, lsf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, lsf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, u4f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            fffVar = new Object();
        }
        Throwable th2 = th;
        f = fffVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(mxf mxfVar) {
        lsf lsfVar;
        luf lufVar;
        u4f u4fVar;
        u4f u4fVar2;
        u4f u4fVar3;
        do {
            lsfVar = mxfVar.c;
            lufVar = f;
        } while (!lufVar.e(mxfVar, lsfVar, lsf.c));
        while (true) {
            u4fVar = null;
            if (lsfVar == null) {
                break;
            }
            Thread thread = lsfVar.a;
            if (thread != null) {
                lsfVar.a = null;
                LockSupport.unpark(thread);
            }
            lsfVar = lsfVar.b;
        }
        do {
            u4fVar2 = mxfVar.b;
        } while (!lufVar.c(mxfVar, u4fVar2, u4f.d));
        while (true) {
            u4fVar3 = u4fVar;
            u4fVar = u4fVar2;
            if (u4fVar == null) {
                break;
            }
            u4fVar2 = u4fVar.c;
            u4fVar.c = u4fVar3;
        }
        while (u4fVar3 != null) {
            Runnable runnable = u4fVar3.a;
            u4f u4fVar4 = u4fVar3.c;
            f(runnable, u4fVar3.b);
            u4fVar3 = u4fVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", yz6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof yle)) {
            if (!(obj instanceof pye)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((pye) obj).a);
        }
        CancellationException cancellationException = ((yle) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return j19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        u4f u4fVar = this.b;
        u4f u4fVar2 = u4f.d;
        if (u4fVar != u4fVar2) {
            u4f u4fVar3 = new u4f(runnable, executor);
            do {
                u4fVar3.c = u4fVar;
                if (f.c(this, u4fVar, u4fVar3)) {
                    return;
                }
                u4fVar = this.b;
            } while (u4fVar != u4fVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        yle yleVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                yleVar = new yle(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                yleVar = yle.b;
            } else {
                yleVar = yle.c;
            }
            if (f.d(this, obj, yleVar)) {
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

    public final void g(lsf lsfVar) {
        lsfVar.a = null;
        while (true) {
            lsf lsfVar2 = this.c;
            if (lsfVar2 != lsf.c) {
                lsf lsfVar3 = null;
                while (lsfVar2 != null) {
                    lsf lsfVar4 = lsfVar2.b;
                    if (lsfVar2.a != null) {
                        lsfVar3 = lsfVar2;
                    } else if (lsfVar3 != null) {
                        lsfVar3.b = lsfVar4;
                        if (lsfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, lsfVar2, lsfVar4)) {
                    }
                    lsfVar2 = lsfVar4;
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
                lsf lsfVar = this.c;
                lsf lsfVar2 = lsf.c;
                if (lsfVar != lsfVar2) {
                    lsf lsfVar3 = new lsf();
                    do {
                        luf lufVar = f;
                        lufVar.a(lsfVar3, lsfVar);
                        if (lufVar.e(this, lsfVar, lsfVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(lsfVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(lsfVar3);
                        } else {
                            lsfVar = this.c;
                        }
                    } while (lsfVar != lsfVar2);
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
            String mxfVar = toString();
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
                    concat = j19.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(yz6.m(str, " for ", mxfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof yle;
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
        if (this.a instanceof yle) {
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
                j19.A("PENDING, info=[", concat, "]", sb);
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
            lsf lsfVar = this.c;
            lsf lsfVar2 = lsf.c;
            if (lsfVar != lsfVar2) {
                lsf lsfVar3 = new lsf();
                do {
                    luf lufVar = f;
                    lufVar.a(lsfVar3, lsfVar);
                    if (lufVar.e(this, lsfVar, lsfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(lsfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    lsfVar = this.c;
                } while (lsfVar != lsfVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
