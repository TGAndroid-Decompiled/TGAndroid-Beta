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
public class okf implements q2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(okf.class.getName());
    public static final ehf f;
    public static final Object h;
    public volatile Object a;
    public volatile wre b;
    public volatile off c;

    static {
        h2f h2fVar;
        try {
            th = null;
            h2fVar = new h2f(AtomicReferenceFieldUpdater.newUpdater(off.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(off.class, off.class, "b"), AtomicReferenceFieldUpdater.newUpdater(okf.class, off.class, "c"), AtomicReferenceFieldUpdater.newUpdater(okf.class, wre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(okf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            h2fVar = new Object();
        }
        Throwable th2 = th;
        f = h2fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(okf okfVar) {
        off offVar;
        ehf ehfVar;
        wre wreVar;
        wre wreVar2;
        wre wreVar3;
        do {
            offVar = okfVar.c;
            ehfVar = f;
        } while (!ehfVar.e(okfVar, offVar, off.c));
        while (true) {
            wreVar = null;
            if (offVar == null) {
                break;
            }
            Thread thread = offVar.a;
            if (thread != null) {
                offVar.a = null;
                LockSupport.unpark(thread);
            }
            offVar = offVar.b;
        }
        do {
            wreVar2 = okfVar.b;
        } while (!ehfVar.c(okfVar, wreVar2, wre.d));
        while (true) {
            wreVar3 = wreVar;
            wreVar = wreVar2;
            if (wreVar == null) {
                break;
            }
            wreVar2 = wreVar.c;
            wreVar.c = wreVar3;
        }
        while (wreVar3 != null) {
            Runnable runnable = wreVar3.a;
            wre wreVar4 = wreVar3.c;
            f(runnable, wreVar3.b);
            wreVar3 = wreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", io4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof y8e)) {
            if (!(obj instanceof qle)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((qle) obj).a);
        }
        CancellationException cancellationException = ((y8e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return ct8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        wre wreVar = this.b;
        wre wreVar2 = wre.d;
        if (wreVar != wreVar2) {
            wre wreVar3 = new wre(runnable, executor);
            do {
                wreVar3.c = wreVar;
                if (f.c(this, wreVar, wreVar3)) {
                    return;
                }
                wreVar = this.b;
            } while (wreVar != wreVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        y8e y8eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                y8eVar = new y8e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                y8eVar = y8e.b;
            } else {
                y8eVar = y8e.c;
            }
            if (f.d(this, obj, y8eVar)) {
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

    public final void g(off offVar) {
        offVar.a = null;
        while (true) {
            off offVar2 = this.c;
            if (offVar2 != off.c) {
                off offVar3 = null;
                while (offVar2 != null) {
                    off offVar4 = offVar2.b;
                    if (offVar2.a != null) {
                        offVar3 = offVar2;
                    } else if (offVar3 != null) {
                        offVar3.b = offVar4;
                        if (offVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, offVar2, offVar4)) {
                    }
                    offVar2 = offVar4;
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
                off offVar = this.c;
                off offVar2 = off.c;
                if (offVar != offVar2) {
                    off offVar3 = new off();
                    do {
                        ehf ehfVar = f;
                        ehfVar.a(offVar3, offVar);
                        if (ehfVar.e(this, offVar, offVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(offVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(offVar3);
                        } else {
                            offVar = this.c;
                        }
                    } while (offVar != offVar2);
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
            String okfVar = toString();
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
                    concat = ct8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(io4.x(str, " for ", okfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof y8e;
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
        if (this.a instanceof y8e) {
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
                ct8.A("PENDING, info=[", concat, "]", sb);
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
            off offVar = this.c;
            off offVar2 = off.c;
            if (offVar != offVar2) {
                off offVar3 = new off();
                do {
                    ehf ehfVar = f;
                    ehfVar.a(offVar3, offVar);
                    if (ehfVar.e(this, offVar, offVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(offVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    offVar = this.c;
                } while (offVar != offVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
