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
public class ekf implements g2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ekf.class.getName());
    public static final ugf f;
    public static final Object h;
    public volatile Object a;
    public volatile mre b;
    public volatile eff c;

    static {
        x1f x1fVar;
        try {
            th = null;
            x1fVar = new x1f(AtomicReferenceFieldUpdater.newUpdater(eff.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(eff.class, eff.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, eff.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, mre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            x1fVar = new Object();
        }
        Throwable th2 = th;
        f = x1fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ekf ekfVar) {
        eff effVar;
        ugf ugfVar;
        mre mreVar;
        mre mreVar2;
        mre mreVar3;
        do {
            effVar = ekfVar.c;
            ugfVar = f;
        } while (!ugfVar.e(ekfVar, effVar, eff.c));
        while (true) {
            mreVar = null;
            if (effVar == null) {
                break;
            }
            Thread thread = effVar.a;
            if (thread != null) {
                effVar.a = null;
                LockSupport.unpark(thread);
            }
            effVar = effVar.b;
        }
        do {
            mreVar2 = ekfVar.b;
        } while (!ugfVar.c(ekfVar, mreVar2, mre.d));
        while (true) {
            mreVar3 = mreVar;
            mreVar = mreVar2;
            if (mreVar == null) {
                break;
            }
            mreVar2 = mreVar.c;
            mreVar.c = mreVar3;
        }
        while (mreVar3 != null) {
            Runnable runnable = mreVar3.a;
            mre mreVar4 = mreVar3.c;
            f(runnable, mreVar3.b);
            mreVar3 = mreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", go4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof o8e)) {
            if (!(obj instanceof gle)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((gle) obj).a);
        }
        CancellationException cancellationException = ((o8e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return zs8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        mre mreVar = this.b;
        mre mreVar2 = mre.d;
        if (mreVar != mreVar2) {
            mre mreVar3 = new mre(runnable, executor);
            do {
                mreVar3.c = mreVar;
                if (f.c(this, mreVar, mreVar3)) {
                    return;
                }
                mreVar = this.b;
            } while (mreVar != mreVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        o8e o8eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                o8eVar = new o8e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                o8eVar = o8e.b;
            } else {
                o8eVar = o8e.c;
            }
            if (f.d(this, obj, o8eVar)) {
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

    public final void g(eff effVar) {
        effVar.a = null;
        while (true) {
            eff effVar2 = this.c;
            if (effVar2 != eff.c) {
                eff effVar3 = null;
                while (effVar2 != null) {
                    eff effVar4 = effVar2.b;
                    if (effVar2.a != null) {
                        effVar3 = effVar2;
                    } else if (effVar3 != null) {
                        effVar3.b = effVar4;
                        if (effVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, effVar2, effVar4)) {
                    }
                    effVar2 = effVar4;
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
                eff effVar = this.c;
                eff effVar2 = eff.c;
                if (effVar != effVar2) {
                    eff effVar3 = new eff();
                    do {
                        ugf ugfVar = f;
                        ugfVar.a(effVar3, effVar);
                        if (ugfVar.e(this, effVar, effVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(effVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(effVar3);
                        } else {
                            effVar = this.c;
                        }
                    } while (effVar != effVar2);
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
            String ekfVar = toString();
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
                    concat = zs8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(go4.x(str, " for ", ekfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof o8e;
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
        if (this.a instanceof o8e) {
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
                zs8.A("PENDING, info=[", concat, "]", sb);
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
            eff effVar = this.c;
            eff effVar2 = eff.c;
            if (effVar != effVar2) {
                eff effVar3 = new eff();
                do {
                    ugf ugfVar = f;
                    ugfVar.a(effVar3, effVar);
                    if (ugfVar.e(this, effVar, effVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(effVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    effVar = this.c;
                } while (effVar != effVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
