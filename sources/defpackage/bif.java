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
public class bif implements b0e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(bif.class.getName());
    public static final pef f;
    public static final Object h;
    public volatile Object a;
    public volatile ipe b;
    public volatile bdf c;

    static {
        tze tzeVar;
        try {
            th = null;
            tzeVar = new tze(AtomicReferenceFieldUpdater.newUpdater(bdf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bdf.class, bdf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bif.class, bdf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(bif.class, ipe.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bif.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            tzeVar = new Object();
        }
        Throwable th2 = th;
        f = tzeVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(bif bifVar) {
        bdf bdfVar;
        pef pefVar;
        ipe ipeVar;
        ipe ipeVar2;
        ipe ipeVar3;
        do {
            bdfVar = bifVar.c;
            pefVar = f;
        } while (!pefVar.e(bifVar, bdfVar, bdf.c));
        while (true) {
            ipeVar = null;
            if (bdfVar == null) {
                break;
            }
            Thread thread = bdfVar.a;
            if (thread != null) {
                bdfVar.a = null;
                LockSupport.unpark(thread);
            }
            bdfVar = bdfVar.b;
        }
        do {
            ipeVar2 = bifVar.b;
        } while (!pefVar.c(bifVar, ipeVar2, ipe.d));
        while (true) {
            ipeVar3 = ipeVar;
            ipeVar = ipeVar2;
            if (ipeVar == null) {
                break;
            }
            ipeVar2 = ipeVar.c;
            ipeVar.c = ipeVar3;
        }
        while (ipeVar3 != null) {
            Runnable runnable = ipeVar3.a;
            ipe ipeVar4 = ipeVar3.c;
            f(runnable, ipeVar3.b);
            ipeVar3 = ipeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", xg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof k6e)) {
            if (!(obj instanceof cje)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((cje) obj).a);
        }
        CancellationException cancellationException = ((k6e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return er8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ipe ipeVar = this.b;
        ipe ipeVar2 = ipe.d;
        if (ipeVar != ipeVar2) {
            ipe ipeVar3 = new ipe(runnable, executor);
            do {
                ipeVar3.c = ipeVar;
                if (f.c(this, ipeVar, ipeVar3)) {
                    return;
                }
                ipeVar = this.b;
            } while (ipeVar != ipeVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        k6e k6eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                k6eVar = new k6e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                k6eVar = k6e.b;
            } else {
                k6eVar = k6e.c;
            }
            if (f.d(this, obj, k6eVar)) {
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

    public final void g(bdf bdfVar) {
        bdfVar.a = null;
        while (true) {
            bdf bdfVar2 = this.c;
            if (bdfVar2 != bdf.c) {
                bdf bdfVar3 = null;
                while (bdfVar2 != null) {
                    bdf bdfVar4 = bdfVar2.b;
                    if (bdfVar2.a != null) {
                        bdfVar3 = bdfVar2;
                    } else if (bdfVar3 != null) {
                        bdfVar3.b = bdfVar4;
                        if (bdfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, bdfVar2, bdfVar4)) {
                    }
                    bdfVar2 = bdfVar4;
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
                bdf bdfVar = this.c;
                bdf bdfVar2 = bdf.c;
                if (bdfVar != bdfVar2) {
                    bdf bdfVar3 = new bdf();
                    do {
                        pef pefVar = f;
                        pefVar.a(bdfVar3, bdfVar);
                        if (pefVar.e(this, bdfVar, bdfVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(bdfVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(bdfVar3);
                        } else {
                            bdfVar = this.c;
                        }
                    } while (bdfVar != bdfVar2);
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
            String bifVar = toString();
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
                    concat = er8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(xg4.y(str, " for ", bifVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof k6e;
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
        if (this.a instanceof k6e) {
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
                er8.z("PENDING, info=[", concat, "]", sb);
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
            bdf bdfVar = this.c;
            bdf bdfVar2 = bdf.c;
            if (bdfVar != bdfVar2) {
                bdf bdfVar3 = new bdf();
                do {
                    pef pefVar = f;
                    pefVar.a(bdfVar3, bdfVar);
                    if (pefVar.e(this, bdfVar, bdfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(bdfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    bdfVar = this.c;
                } while (bdfVar != bdfVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
