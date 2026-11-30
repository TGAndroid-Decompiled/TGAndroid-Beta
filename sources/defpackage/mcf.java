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
public class mcf implements mud {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(mcf.class.getName());
    public static final v8f f;
    public static final Object h;
    public volatile Object a;
    public volatile tje b;
    public volatile m7f c;

    static {
        fue fueVar;
        try {
            th = null;
            fueVar = new fue(AtomicReferenceFieldUpdater.newUpdater(m7f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(m7f.class, m7f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mcf.class, m7f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(mcf.class, tje.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mcf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            fueVar = new Object();
        }
        Throwable th2 = th;
        f = fueVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(mcf mcfVar) {
        m7f m7fVar;
        v8f v8fVar;
        tje tjeVar;
        tje tjeVar2;
        tje tjeVar3;
        do {
            m7fVar = mcfVar.c;
            v8fVar = f;
        } while (!v8fVar.e(mcfVar, m7fVar, m7f.c));
        while (true) {
            tjeVar = null;
            if (m7fVar == null) {
                break;
            }
            Thread thread = m7fVar.a;
            if (thread != null) {
                m7fVar.a = null;
                LockSupport.unpark(thread);
            }
            m7fVar = m7fVar.b;
        }
        do {
            tjeVar2 = mcfVar.b;
        } while (!v8fVar.c(mcfVar, tjeVar2, tje.d));
        while (true) {
            tjeVar3 = tjeVar;
            tjeVar = tjeVar2;
            if (tjeVar == null) {
                break;
            }
            tjeVar2 = tjeVar.c;
            tjeVar.c = tjeVar3;
        }
        while (tjeVar3 != null) {
            Runnable runnable = tjeVar3.a;
            tje tjeVar4 = tjeVar3.c;
            f(runnable, tjeVar3.b);
            tjeVar3 = tjeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", me4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof u0e)) {
            if (!(obj instanceof mde)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((mde) obj).a);
        }
        CancellationException cancellationException = ((u0e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return km8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        tje tjeVar = this.b;
        tje tjeVar2 = tje.d;
        if (tjeVar != tjeVar2) {
            tje tjeVar3 = new tje(runnable, executor);
            do {
                tjeVar3.c = tjeVar;
                if (f.c(this, tjeVar, tjeVar3)) {
                    return;
                }
                tjeVar = this.b;
            } while (tjeVar != tjeVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        u0e u0eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                u0eVar = new u0e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                u0eVar = u0e.b;
            } else {
                u0eVar = u0e.c;
            }
            if (f.d(this, obj, u0eVar)) {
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

    public final void g(m7f m7fVar) {
        m7fVar.a = null;
        while (true) {
            m7f m7fVar2 = this.c;
            if (m7fVar2 != m7f.c) {
                m7f m7fVar3 = null;
                while (m7fVar2 != null) {
                    m7f m7fVar4 = m7fVar2.b;
                    if (m7fVar2.a != null) {
                        m7fVar3 = m7fVar2;
                    } else if (m7fVar3 != null) {
                        m7fVar3.b = m7fVar4;
                        if (m7fVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, m7fVar2, m7fVar4)) {
                    }
                    m7fVar2 = m7fVar4;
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
                m7f m7fVar = this.c;
                m7f m7fVar2 = m7f.c;
                if (m7fVar != m7fVar2) {
                    m7f m7fVar3 = new m7f();
                    do {
                        v8f v8fVar = f;
                        v8fVar.a(m7fVar3, m7fVar);
                        if (v8fVar.e(this, m7fVar, m7fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(m7fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(m7fVar3);
                        } else {
                            m7fVar = this.c;
                        }
                    } while (m7fVar != m7fVar2);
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
            String mcfVar = toString();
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
                    concat = km8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(me4.y(str, " for ", mcfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof u0e;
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
        if (this.a instanceof u0e) {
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
                km8.z("PENDING, info=[", concat, "]", sb);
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
            m7f m7fVar = this.c;
            m7f m7fVar2 = m7f.c;
            if (m7fVar != m7fVar2) {
                m7f m7fVar3 = new m7f();
                do {
                    v8f v8fVar = f;
                    v8fVar.a(m7fVar3, m7fVar);
                    if (v8fVar.e(this, m7fVar, m7fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(m7fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    m7fVar = this.c;
                } while (m7fVar != m7fVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
