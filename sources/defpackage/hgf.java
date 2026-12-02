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
public class hgf implements iyd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(hgf.class.getName());
    public static final scf f;
    public static final Object h;
    public volatile Object a;
    public volatile one b;
    public volatile hbf c;

    static {
        zxe zxeVar;
        try {
            th = null;
            zxeVar = new zxe(AtomicReferenceFieldUpdater.newUpdater(hbf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(hbf.class, hbf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(hgf.class, hbf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(hgf.class, one.class, "b"), AtomicReferenceFieldUpdater.newUpdater(hgf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            zxeVar = new Object();
        }
        Throwable th2 = th;
        f = zxeVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(hgf hgfVar) {
        hbf hbfVar;
        scf scfVar;
        one oneVar;
        one oneVar2;
        one oneVar3;
        do {
            hbfVar = hgfVar.c;
            scfVar = f;
        } while (!scfVar.e(hgfVar, hbfVar, hbf.c));
        while (true) {
            oneVar = null;
            if (hbfVar == null) {
                break;
            }
            Thread thread = hbfVar.a;
            if (thread != null) {
                hbfVar.a = null;
                LockSupport.unpark(thread);
            }
            hbfVar = hbfVar.b;
        }
        do {
            oneVar2 = hgfVar.b;
        } while (!scfVar.c(hgfVar, oneVar2, one.d));
        while (true) {
            oneVar3 = oneVar;
            oneVar = oneVar2;
            if (oneVar == null) {
                break;
            }
            oneVar2 = oneVar.c;
            oneVar.c = oneVar3;
        }
        while (oneVar3 != null) {
            Runnable runnable = oneVar3.a;
            one oneVar4 = oneVar3.c;
            f(runnable, oneVar3.b);
            oneVar3 = oneVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", jg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof q4e)) {
            if (!(obj instanceof ihe)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((ihe) obj).a);
        }
        CancellationException cancellationException = ((q4e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return op8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        one oneVar = this.b;
        one oneVar2 = one.d;
        if (oneVar != oneVar2) {
            one oneVar3 = new one(runnable, executor);
            do {
                oneVar3.c = oneVar;
                if (f.c(this, oneVar, oneVar3)) {
                    return;
                }
                oneVar = this.b;
            } while (oneVar != oneVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        q4e q4eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                q4eVar = new q4e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                q4eVar = q4e.b;
            } else {
                q4eVar = q4e.c;
            }
            if (f.d(this, obj, q4eVar)) {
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

    public final void g(hbf hbfVar) {
        hbfVar.a = null;
        while (true) {
            hbf hbfVar2 = this.c;
            if (hbfVar2 != hbf.c) {
                hbf hbfVar3 = null;
                while (hbfVar2 != null) {
                    hbf hbfVar4 = hbfVar2.b;
                    if (hbfVar2.a != null) {
                        hbfVar3 = hbfVar2;
                    } else if (hbfVar3 != null) {
                        hbfVar3.b = hbfVar4;
                        if (hbfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, hbfVar2, hbfVar4)) {
                    }
                    hbfVar2 = hbfVar4;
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
                hbf hbfVar = this.c;
                hbf hbfVar2 = hbf.c;
                if (hbfVar != hbfVar2) {
                    hbf hbfVar3 = new hbf();
                    do {
                        scf scfVar = f;
                        scfVar.a(hbfVar3, hbfVar);
                        if (scfVar.e(this, hbfVar, hbfVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(hbfVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(hbfVar3);
                        } else {
                            hbfVar = this.c;
                        }
                    } while (hbfVar != hbfVar2);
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
            String hgfVar = toString();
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
                    concat = op8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jg4.y(str, " for ", hgfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof q4e;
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
        if (this.a instanceof q4e) {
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
                op8.z("PENDING, info=[", concat, "]", sb);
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
            hbf hbfVar = this.c;
            hbf hbfVar2 = hbf.c;
            if (hbfVar != hbfVar2) {
                hbf hbfVar3 = new hbf();
                do {
                    scf scfVar = f;
                    scfVar.a(hbfVar3, hbfVar);
                    if (scfVar.e(this, hbfVar, hbfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(hbfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    hbfVar = this.c;
                } while (hbfVar != hbfVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
