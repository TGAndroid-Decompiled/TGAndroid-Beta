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
public class sgh implements wyf {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(sgh.class.getName());
    public static final vdh f;
    public static final Object h;
    public volatile Object a;
    public volatile aog b;
    public volatile rbh c;

    static {
        lyg lygVar;
        try {
            th = null;
            lygVar = new lyg(AtomicReferenceFieldUpdater.newUpdater(rbh.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(rbh.class, rbh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, rbh.class, "c"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, aog.class, "b"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            lygVar = new Object();
        }
        Throwable th2 = th;
        f = lygVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(sgh sghVar) {
        rbh rbhVar;
        vdh vdhVar;
        aog aogVar;
        aog aogVar2;
        aog aogVar3;
        do {
            rbhVar = sghVar.c;
            vdhVar = f;
        } while (!vdhVar.e(sghVar, rbhVar, rbh.c));
        while (true) {
            aogVar = null;
            if (rbhVar == null) {
                break;
            }
            Thread thread = rbhVar.a;
            if (thread != null) {
                rbhVar.a = null;
                LockSupport.unpark(thread);
            }
            rbhVar = rbhVar.b;
        }
        do {
            aogVar2 = sghVar.b;
        } while (!vdhVar.c(sghVar, aogVar2, aog.d));
        while (true) {
            aogVar3 = aogVar;
            aogVar = aogVar2;
            if (aogVar == null) {
                break;
            }
            aogVar2 = aogVar.c;
            aogVar.c = aogVar3;
        }
        while (aogVar3 != null) {
            Runnable runnable = aogVar3.a;
            aog aogVar4 = aogVar3.c;
            f(runnable, aogVar3.b);
            aogVar3 = aogVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof e5g)) {
            if (!(obj instanceof vhg)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((vhg) obj).a);
        }
        CancellationException cancellationException = ((e5g) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return g19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        aog aogVar = this.b;
        aog aogVar2 = aog.d;
        if (aogVar != aogVar2) {
            aog aogVar3 = new aog(runnable, executor);
            do {
                aogVar3.c = aogVar;
                if (f.c(this, aogVar, aogVar3)) {
                    return;
                }
                aogVar = this.b;
            } while (aogVar != aogVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        e5g e5gVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                e5gVar = new e5g(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                e5gVar = e5g.b;
            } else {
                e5gVar = e5g.c;
            }
            if (f.d(this, obj, e5gVar)) {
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

    public final void g(rbh rbhVar) {
        rbhVar.a = null;
        while (true) {
            rbh rbhVar2 = this.c;
            if (rbhVar2 != rbh.c) {
                rbh rbhVar3 = null;
                while (rbhVar2 != null) {
                    rbh rbhVar4 = rbhVar2.b;
                    if (rbhVar2.a != null) {
                        rbhVar3 = rbhVar2;
                    } else if (rbhVar3 != null) {
                        rbhVar3.b = rbhVar4;
                        if (rbhVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, rbhVar2, rbhVar4)) {
                    }
                    rbhVar2 = rbhVar4;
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
                rbh rbhVar = this.c;
                rbh rbhVar2 = rbh.c;
                if (rbhVar != rbhVar2) {
                    rbh rbhVar3 = new rbh();
                    do {
                        vdh vdhVar = f;
                        vdhVar.a(rbhVar3, rbhVar);
                        if (vdhVar.e(this, rbhVar, rbhVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(rbhVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(rbhVar3);
                        } else {
                            rbhVar = this.c;
                        }
                    } while (rbhVar != rbhVar2);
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
            String sghVar = toString();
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
                    concat = g19.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(qz6.n(str, " for ", sghVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof e5g;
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
        if (this.a instanceof e5g) {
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
                g19.A("PENDING, info=[", concat, "]", sb);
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
            rbh rbhVar = this.c;
            rbh rbhVar2 = rbh.c;
            if (rbhVar != rbhVar2) {
                rbh rbhVar3 = new rbh();
                do {
                    vdh vdhVar = f;
                    vdhVar.a(rbhVar3, rbhVar);
                    if (vdhVar.e(this, rbhVar, rbhVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(rbhVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    rbhVar = this.c;
                } while (rbhVar != rbhVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
