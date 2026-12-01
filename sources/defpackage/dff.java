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
public class dff implements exd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(dff.class.getName());
    public static final obf f;
    public static final Object h;
    public volatile Object a;
    public volatile lme b;
    public volatile daf c;

    static {
        xwe xweVar;
        try {
            th = null;
            xweVar = new xwe(AtomicReferenceFieldUpdater.newUpdater(daf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(daf.class, daf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dff.class, daf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(dff.class, lme.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dff.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            xweVar = new Object();
        }
        Throwable th2 = th;
        f = xweVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(dff dffVar) {
        daf dafVar;
        obf obfVar;
        lme lmeVar;
        lme lmeVar2;
        lme lmeVar3;
        do {
            dafVar = dffVar.c;
            obfVar = f;
        } while (!obfVar.e(dffVar, dafVar, daf.c));
        while (true) {
            lmeVar = null;
            if (dafVar == null) {
                break;
            }
            Thread thread = dafVar.a;
            if (thread != null) {
                dafVar.a = null;
                LockSupport.unpark(thread);
            }
            dafVar = dafVar.b;
        }
        do {
            lmeVar2 = dffVar.b;
        } while (!obfVar.c(dffVar, lmeVar2, lme.d));
        while (true) {
            lmeVar3 = lmeVar;
            lmeVar = lmeVar2;
            if (lmeVar == null) {
                break;
            }
            lmeVar2 = lmeVar.c;
            lmeVar.c = lmeVar3;
        }
        while (lmeVar3 != null) {
            Runnable runnable = lmeVar3.a;
            lme lmeVar4 = lmeVar3.c;
            f(runnable, lmeVar3.b);
            lmeVar3 = lmeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof m3e)) {
            if (!(obj instanceof fge)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((fge) obj).a);
        }
        CancellationException cancellationException = ((m3e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return vo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        lme lmeVar = this.b;
        lme lmeVar2 = lme.d;
        if (lmeVar != lmeVar2) {
            lme lmeVar3 = new lme(runnable, executor);
            do {
                lmeVar3.c = lmeVar;
                if (f.c(this, lmeVar, lmeVar3)) {
                    return;
                }
                lmeVar = this.b;
            } while (lmeVar != lmeVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        m3e m3eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                m3eVar = new m3e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                m3eVar = m3e.b;
            } else {
                m3eVar = m3e.c;
            }
            if (f.d(this, obj, m3eVar)) {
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

    public final void g(daf dafVar) {
        dafVar.a = null;
        while (true) {
            daf dafVar2 = this.c;
            if (dafVar2 != daf.c) {
                daf dafVar3 = null;
                while (dafVar2 != null) {
                    daf dafVar4 = dafVar2.b;
                    if (dafVar2.a != null) {
                        dafVar3 = dafVar2;
                    } else if (dafVar3 != null) {
                        dafVar3.b = dafVar4;
                        if (dafVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, dafVar2, dafVar4)) {
                    }
                    dafVar2 = dafVar4;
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
                daf dafVar = this.c;
                daf dafVar2 = daf.c;
                if (dafVar != dafVar2) {
                    daf dafVar3 = new daf();
                    do {
                        obf obfVar = f;
                        obfVar.a(dafVar3, dafVar);
                        if (obfVar.e(this, dafVar, dafVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(dafVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(dafVar3);
                        } else {
                            dafVar = this.c;
                        }
                    } while (dafVar != dafVar2);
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
            String dffVar = toString();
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
                    concat = vo8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(rw6.o(str, " for ", dffVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof m3e;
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
        if (this.a instanceof m3e) {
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
                vo8.z("PENDING, info=[", concat, "]", sb);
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
            daf dafVar = this.c;
            daf dafVar2 = daf.c;
            if (dafVar != dafVar2) {
                daf dafVar3 = new daf();
                do {
                    obf obfVar = f;
                    obfVar.a(dafVar3, dafVar);
                    if (obfVar.e(this, dafVar, dafVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(dafVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    dafVar = this.c;
                } while (dafVar != dafVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
