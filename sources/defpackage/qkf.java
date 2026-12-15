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
public class qkf implements s2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(qkf.class.getName());
    public static final ghf f;
    public static final Object h;
    public volatile Object a;
    public volatile yre b;
    public volatile qff c;

    static {
        j2f j2fVar;
        try {
            th = null;
            j2fVar = new j2f(AtomicReferenceFieldUpdater.newUpdater(qff.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(qff.class, qff.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, qff.class, "c"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, yre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            j2fVar = new Object();
        }
        Throwable th2 = th;
        f = j2fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(qkf qkfVar) {
        qff qffVar;
        ghf ghfVar;
        yre yreVar;
        yre yreVar2;
        yre yreVar3;
        do {
            qffVar = qkfVar.c;
            ghfVar = f;
        } while (!ghfVar.e(qkfVar, qffVar, qff.c));
        while (true) {
            yreVar = null;
            if (qffVar == null) {
                break;
            }
            Thread thread = qffVar.a;
            if (thread != null) {
                qffVar.a = null;
                LockSupport.unpark(thread);
            }
            qffVar = qffVar.b;
        }
        do {
            yreVar2 = qkfVar.b;
        } while (!ghfVar.c(qkfVar, yreVar2, yre.d));
        while (true) {
            yreVar3 = yreVar;
            yreVar = yreVar2;
            if (yreVar == null) {
                break;
            }
            yreVar2 = yreVar.c;
            yreVar.c = yreVar3;
        }
        while (yreVar3 != null) {
            Runnable runnable = yreVar3.a;
            yre yreVar4 = yreVar3.c;
            f(runnable, yreVar3.b);
            yreVar3 = yreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof a9e)) {
            if (!(obj instanceof sle)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((sle) obj).a);
        }
        CancellationException cancellationException = ((a9e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return dt8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        yre yreVar = this.b;
        yre yreVar2 = yre.d;
        if (yreVar != yreVar2) {
            yre yreVar3 = new yre(runnable, executor);
            do {
                yreVar3.c = yreVar;
                if (f.c(this, yreVar, yreVar3)) {
                    return;
                }
                yreVar = this.b;
            } while (yreVar != yreVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        a9e a9eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                a9eVar = new a9e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                a9eVar = a9e.b;
            } else {
                a9eVar = a9e.c;
            }
            if (f.d(this, obj, a9eVar)) {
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

    public final void g(qff qffVar) {
        qffVar.a = null;
        while (true) {
            qff qffVar2 = this.c;
            if (qffVar2 != qff.c) {
                qff qffVar3 = null;
                while (qffVar2 != null) {
                    qff qffVar4 = qffVar2.b;
                    if (qffVar2.a != null) {
                        qffVar3 = qffVar2;
                    } else if (qffVar3 != null) {
                        qffVar3.b = qffVar4;
                        if (qffVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, qffVar2, qffVar4)) {
                    }
                    qffVar2 = qffVar4;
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
                qff qffVar = this.c;
                qff qffVar2 = qff.c;
                if (qffVar != qffVar2) {
                    qff qffVar3 = new qff();
                    do {
                        ghf ghfVar = f;
                        ghfVar.a(qffVar3, qffVar);
                        if (ghfVar.e(this, qffVar, qffVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(qffVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(qffVar3);
                        } else {
                            qffVar = this.c;
                        }
                    } while (qffVar != qffVar2);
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
            String qkfVar = toString();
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
                    concat = dt8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jo4.x(str, " for ", qkfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof a9e;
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
        if (this.a instanceof a9e) {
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
                dt8.A("PENDING, info=[", concat, "]", sb);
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
            qff qffVar = this.c;
            qff qffVar2 = qff.c;
            if (qffVar != qffVar2) {
                qff qffVar3 = new qff();
                do {
                    ghf ghfVar = f;
                    ghfVar.a(qffVar3, qffVar);
                    if (ghfVar.e(this, qffVar, qffVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(qffVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    qffVar = this.c;
                } while (qffVar != qffVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
