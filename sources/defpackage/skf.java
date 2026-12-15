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
public class skf implements u2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(skf.class.getName());
    public static final ihf f;
    public static final Object h;
    public volatile Object a;
    public volatile ase b;
    public volatile sff c;

    static {
        l2f l2fVar;
        try {
            th = null;
            l2fVar = new l2f(AtomicReferenceFieldUpdater.newUpdater(sff.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(sff.class, sff.class, "b"), AtomicReferenceFieldUpdater.newUpdater(skf.class, sff.class, "c"), AtomicReferenceFieldUpdater.newUpdater(skf.class, ase.class, "b"), AtomicReferenceFieldUpdater.newUpdater(skf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            l2fVar = new Object();
        }
        Throwable th2 = th;
        f = l2fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(skf skfVar) {
        sff sffVar;
        ihf ihfVar;
        ase aseVar;
        ase aseVar2;
        ase aseVar3;
        do {
            sffVar = skfVar.c;
            ihfVar = f;
        } while (!ihfVar.e(skfVar, sffVar, sff.c));
        while (true) {
            aseVar = null;
            if (sffVar == null) {
                break;
            }
            Thread thread = sffVar.a;
            if (thread != null) {
                sffVar.a = null;
                LockSupport.unpark(thread);
            }
            sffVar = sffVar.b;
        }
        do {
            aseVar2 = skfVar.b;
        } while (!ihfVar.c(skfVar, aseVar2, ase.d));
        while (true) {
            aseVar3 = aseVar;
            aseVar = aseVar2;
            if (aseVar == null) {
                break;
            }
            aseVar2 = aseVar.c;
            aseVar.c = aseVar3;
        }
        while (aseVar3 != null) {
            Runnable runnable = aseVar3.a;
            ase aseVar4 = aseVar3.c;
            f(runnable, aseVar3.b);
            aseVar3 = aseVar4;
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
        if (!(obj instanceof c9e)) {
            if (!(obj instanceof ule)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((ule) obj).a);
        }
        CancellationException cancellationException = ((c9e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return ft8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ase aseVar = this.b;
        ase aseVar2 = ase.d;
        if (aseVar != aseVar2) {
            ase aseVar3 = new ase(runnable, executor);
            do {
                aseVar3.c = aseVar;
                if (f.c(this, aseVar, aseVar3)) {
                    return;
                }
                aseVar = this.b;
            } while (aseVar != aseVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        c9e c9eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                c9eVar = new c9e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                c9eVar = c9e.b;
            } else {
                c9eVar = c9e.c;
            }
            if (f.d(this, obj, c9eVar)) {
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

    public final void g(sff sffVar) {
        sffVar.a = null;
        while (true) {
            sff sffVar2 = this.c;
            if (sffVar2 != sff.c) {
                sff sffVar3 = null;
                while (sffVar2 != null) {
                    sff sffVar4 = sffVar2.b;
                    if (sffVar2.a != null) {
                        sffVar3 = sffVar2;
                    } else if (sffVar3 != null) {
                        sffVar3.b = sffVar4;
                        if (sffVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, sffVar2, sffVar4)) {
                    }
                    sffVar2 = sffVar4;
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
                sff sffVar = this.c;
                sff sffVar2 = sff.c;
                if (sffVar != sffVar2) {
                    sff sffVar3 = new sff();
                    do {
                        ihf ihfVar = f;
                        ihfVar.a(sffVar3, sffVar);
                        if (ihfVar.e(this, sffVar, sffVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(sffVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(sffVar3);
                        } else {
                            sffVar = this.c;
                        }
                    } while (sffVar != sffVar2);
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
            String skfVar = toString();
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
                    concat = ft8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jo4.x(str, " for ", skfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof c9e;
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
        if (this.a instanceof c9e) {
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
                ft8.A("PENDING, info=[", concat, "]", sb);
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
            sff sffVar = this.c;
            sff sffVar2 = sff.c;
            if (sffVar != sffVar2) {
                sff sffVar3 = new sff();
                do {
                    ihf ihfVar = f;
                    ihfVar.a(sffVar3, sffVar);
                    if (ihfVar.e(this, sffVar, sffVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(sffVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    sffVar = this.c;
                } while (sffVar != sffVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
