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
public class gff implements hxd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(gff.class.getName());
    public static final rbf f;
    public static final Object h;
    public volatile Object a;
    public volatile ome b;
    public volatile gaf c;

    static {
        axe axeVar;
        try {
            th = null;
            axeVar = new axe(AtomicReferenceFieldUpdater.newUpdater(gaf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gaf.class, gaf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gff.class, gaf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(gff.class, ome.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gff.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            axeVar = new Object();
        }
        Throwable th2 = th;
        f = axeVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(gff gffVar) {
        gaf gafVar;
        rbf rbfVar;
        ome omeVar;
        ome omeVar2;
        ome omeVar3;
        do {
            gafVar = gffVar.c;
            rbfVar = f;
        } while (!rbfVar.e(gffVar, gafVar, gaf.c));
        while (true) {
            omeVar = null;
            if (gafVar == null) {
                break;
            }
            Thread thread = gafVar.a;
            if (thread != null) {
                gafVar.a = null;
                LockSupport.unpark(thread);
            }
            gafVar = gafVar.b;
        }
        do {
            omeVar2 = gffVar.b;
        } while (!rbfVar.c(gffVar, omeVar2, ome.d));
        while (true) {
            omeVar3 = omeVar;
            omeVar = omeVar2;
            if (omeVar == null) {
                break;
            }
            omeVar2 = omeVar.c;
            omeVar.c = omeVar3;
        }
        while (omeVar3 != null) {
            Runnable runnable = omeVar3.a;
            ome omeVar4 = omeVar3.c;
            f(runnable, omeVar3.b);
            omeVar3 = omeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", of4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof p3e)) {
            if (!(obj instanceof ige)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((ige) obj).a);
        }
        CancellationException cancellationException = ((p3e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return yo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ome omeVar = this.b;
        ome omeVar2 = ome.d;
        if (omeVar != omeVar2) {
            ome omeVar3 = new ome(runnable, executor);
            do {
                omeVar3.c = omeVar;
                if (f.c(this, omeVar, omeVar3)) {
                    return;
                }
                omeVar = this.b;
            } while (omeVar != omeVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        p3e p3eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                p3eVar = new p3e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                p3eVar = p3e.b;
            } else {
                p3eVar = p3e.c;
            }
            if (f.d(this, obj, p3eVar)) {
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

    public final void g(gaf gafVar) {
        gafVar.a = null;
        while (true) {
            gaf gafVar2 = this.c;
            if (gafVar2 != gaf.c) {
                gaf gafVar3 = null;
                while (gafVar2 != null) {
                    gaf gafVar4 = gafVar2.b;
                    if (gafVar2.a != null) {
                        gafVar3 = gafVar2;
                    } else if (gafVar3 != null) {
                        gafVar3.b = gafVar4;
                        if (gafVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, gafVar2, gafVar4)) {
                    }
                    gafVar2 = gafVar4;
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
                gaf gafVar = this.c;
                gaf gafVar2 = gaf.c;
                if (gafVar != gafVar2) {
                    gaf gafVar3 = new gaf();
                    do {
                        rbf rbfVar = f;
                        rbfVar.a(gafVar3, gafVar);
                        if (rbfVar.e(this, gafVar, gafVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(gafVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(gafVar3);
                        } else {
                            gafVar = this.c;
                        }
                    } while (gafVar != gafVar2);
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
            String gffVar = toString();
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
                    concat = yo8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(sw6.o(str, " for ", gffVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof p3e;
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
        if (this.a instanceof p3e) {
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
                yo8.z("PENDING, info=[", concat, "]", sb);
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
            gaf gafVar = this.c;
            gaf gafVar2 = gaf.c;
            if (gafVar != gafVar2) {
                gaf gafVar3 = new gaf();
                do {
                    rbf rbfVar = f;
                    rbfVar.a(gafVar3, gafVar);
                    if (rbfVar.e(this, gafVar, gafVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(gafVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    gafVar = this.c;
                } while (gafVar != gafVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
