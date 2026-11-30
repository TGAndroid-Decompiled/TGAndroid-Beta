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
public class eef implements ewd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(eef.class.getName());
    public static final oaf f;
    public static final Object h;
    public volatile Object a;
    public volatile mle b;
    public volatile e9f c;

    static {
        yve yveVar;
        try {
            th = null;
            yveVar = new yve(AtomicReferenceFieldUpdater.newUpdater(e9f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(e9f.class, e9f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(eef.class, e9f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(eef.class, mle.class, "b"), AtomicReferenceFieldUpdater.newUpdater(eef.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            yveVar = new Object();
        }
        Throwable th2 = th;
        f = yveVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(eef eefVar) {
        e9f e9fVar;
        oaf oafVar;
        mle mleVar;
        mle mleVar2;
        mle mleVar3;
        do {
            e9fVar = eefVar.c;
            oafVar = f;
        } while (!oafVar.e(eefVar, e9fVar, e9f.c));
        while (true) {
            mleVar = null;
            if (e9fVar == null) {
                break;
            }
            Thread thread = e9fVar.a;
            if (thread != null) {
                e9fVar.a = null;
                LockSupport.unpark(thread);
            }
            e9fVar = e9fVar.b;
        }
        do {
            mleVar2 = eefVar.b;
        } while (!oafVar.c(eefVar, mleVar2, mle.d));
        while (true) {
            mleVar3 = mleVar;
            mleVar = mleVar2;
            if (mleVar == null) {
                break;
            }
            mleVar2 = mleVar.c;
            mleVar.c = mleVar3;
        }
        while (mleVar3 != null) {
            Runnable runnable = mleVar3.a;
            mle mleVar4 = mleVar3.c;
            f(runnable, mleVar3.b);
            mleVar3 = mleVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", se4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof n2e)) {
            if (!(obj instanceof gfe)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((gfe) obj).a);
        }
        CancellationException cancellationException = ((n2e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return tn8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        mle mleVar = this.b;
        mle mleVar2 = mle.d;
        if (mleVar != mleVar2) {
            mle mleVar3 = new mle(runnable, executor);
            do {
                mleVar3.c = mleVar;
                if (f.c(this, mleVar, mleVar3)) {
                    return;
                }
                mleVar = this.b;
            } while (mleVar != mleVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        n2e n2eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                n2eVar = new n2e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                n2eVar = n2e.b;
            } else {
                n2eVar = n2e.c;
            }
            if (f.d(this, obj, n2eVar)) {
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

    public final void g(e9f e9fVar) {
        e9fVar.a = null;
        while (true) {
            e9f e9fVar2 = this.c;
            if (e9fVar2 != e9f.c) {
                e9f e9fVar3 = null;
                while (e9fVar2 != null) {
                    e9f e9fVar4 = e9fVar2.b;
                    if (e9fVar2.a != null) {
                        e9fVar3 = e9fVar2;
                    } else if (e9fVar3 != null) {
                        e9fVar3.b = e9fVar4;
                        if (e9fVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, e9fVar2, e9fVar4)) {
                    }
                    e9fVar2 = e9fVar4;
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
                e9f e9fVar = this.c;
                e9f e9fVar2 = e9f.c;
                if (e9fVar != e9fVar2) {
                    e9f e9fVar3 = new e9f();
                    do {
                        oaf oafVar = f;
                        oafVar.a(e9fVar3, e9fVar);
                        if (oafVar.e(this, e9fVar, e9fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(e9fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(e9fVar3);
                        } else {
                            e9fVar = this.c;
                        }
                    } while (e9fVar != e9fVar2);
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
            String eefVar = toString();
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
                    concat = tn8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(uv6.o(str, " for ", eefVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof n2e;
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
        if (this.a instanceof n2e) {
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
                tn8.z("PENDING, info=[", concat, "]", sb);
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
            e9f e9fVar = this.c;
            e9f e9fVar2 = e9f.c;
            if (e9fVar != e9fVar2) {
                e9f e9fVar3 = new e9f();
                do {
                    oaf oafVar = f;
                    oafVar.a(e9fVar3, e9fVar);
                    if (oafVar.e(this, e9fVar, e9fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(e9fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    e9fVar = this.c;
                } while (e9fVar != e9fVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
