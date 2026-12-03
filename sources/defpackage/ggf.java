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
public class ggf implements hyd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ggf.class.getName());
    public static final rcf f;
    public static final Object h;
    public volatile Object a;
    public volatile nne b;
    public volatile gbf c;

    static {
        yxe yxeVar;
        try {
            th = null;
            yxeVar = new yxe(AtomicReferenceFieldUpdater.newUpdater(gbf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gbf.class, gbf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, gbf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, nne.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            yxeVar = new Object();
        }
        Throwable th2 = th;
        f = yxeVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ggf ggfVar) {
        gbf gbfVar;
        rcf rcfVar;
        nne nneVar;
        nne nneVar2;
        nne nneVar3;
        do {
            gbfVar = ggfVar.c;
            rcfVar = f;
        } while (!rcfVar.e(ggfVar, gbfVar, gbf.c));
        while (true) {
            nneVar = null;
            if (gbfVar == null) {
                break;
            }
            Thread thread = gbfVar.a;
            if (thread != null) {
                gbfVar.a = null;
                LockSupport.unpark(thread);
            }
            gbfVar = gbfVar.b;
        }
        do {
            nneVar2 = ggfVar.b;
        } while (!rcfVar.c(ggfVar, nneVar2, nne.d));
        while (true) {
            nneVar3 = nneVar;
            nneVar = nneVar2;
            if (nneVar == null) {
                break;
            }
            nneVar2 = nneVar.c;
            nneVar.c = nneVar3;
        }
        while (nneVar3 != null) {
            Runnable runnable = nneVar3.a;
            nne nneVar4 = nneVar3.c;
            f(runnable, nneVar3.b);
            nneVar3 = nneVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", ig4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof p4e)) {
            if (!(obj instanceof hhe)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((hhe) obj).a);
        }
        CancellationException cancellationException = ((p4e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return np8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        nne nneVar = this.b;
        nne nneVar2 = nne.d;
        if (nneVar != nneVar2) {
            nne nneVar3 = new nne(runnable, executor);
            do {
                nneVar3.c = nneVar;
                if (f.c(this, nneVar, nneVar3)) {
                    return;
                }
                nneVar = this.b;
            } while (nneVar != nneVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        p4e p4eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                p4eVar = new p4e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                p4eVar = p4e.b;
            } else {
                p4eVar = p4e.c;
            }
            if (f.d(this, obj, p4eVar)) {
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

    public final void g(gbf gbfVar) {
        gbfVar.a = null;
        while (true) {
            gbf gbfVar2 = this.c;
            if (gbfVar2 != gbf.c) {
                gbf gbfVar3 = null;
                while (gbfVar2 != null) {
                    gbf gbfVar4 = gbfVar2.b;
                    if (gbfVar2.a != null) {
                        gbfVar3 = gbfVar2;
                    } else if (gbfVar3 != null) {
                        gbfVar3.b = gbfVar4;
                        if (gbfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, gbfVar2, gbfVar4)) {
                    }
                    gbfVar2 = gbfVar4;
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
                gbf gbfVar = this.c;
                gbf gbfVar2 = gbf.c;
                if (gbfVar != gbfVar2) {
                    gbf gbfVar3 = new gbf();
                    do {
                        rcf rcfVar = f;
                        rcfVar.a(gbfVar3, gbfVar);
                        if (rcfVar.e(this, gbfVar, gbfVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(gbfVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(gbfVar3);
                        } else {
                            gbfVar = this.c;
                        }
                    } while (gbfVar != gbfVar2);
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
            String ggfVar = toString();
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
                    concat = np8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ig4.y(str, " for ", ggfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof p4e;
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
        if (this.a instanceof p4e) {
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
                np8.z("PENDING, info=[", concat, "]", sb);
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
            gbf gbfVar = this.c;
            gbf gbfVar2 = gbf.c;
            if (gbfVar != gbfVar2) {
                gbf gbfVar3 = new gbf();
                do {
                    rcf rcfVar = f;
                    rcfVar.a(gbfVar3, gbfVar);
                    if (rcfVar.e(this, gbfVar, gbfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(gbfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    gbfVar = this.c;
                } while (gbfVar != gbfVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
