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
public class tai implements xsg {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(tai.class.getName());
    public static final h8i f;
    public static final Object h;
    public volatile Object a;
    public volatile bih b;
    public volatile s5i c;

    static {
        msh mshVar;
        try {
            th = null;
            mshVar = new msh(AtomicReferenceFieldUpdater.newUpdater(s5i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(s5i.class, s5i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(tai.class, s5i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(tai.class, bih.class, "b"), AtomicReferenceFieldUpdater.newUpdater(tai.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            mshVar = new Object();
        }
        Throwable th2 = th;
        f = mshVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(tai taiVar) {
        s5i s5iVar;
        h8i h8iVar;
        bih bihVar;
        bih bihVar2;
        bih bihVar3;
        do {
            s5iVar = taiVar.c;
            h8iVar = f;
        } while (!h8iVar.e(taiVar, s5iVar, s5i.c));
        while (true) {
            bihVar = null;
            if (s5iVar == null) {
                break;
            }
            Thread thread = s5iVar.a;
            if (thread != null) {
                s5iVar.a = null;
                LockSupport.unpark(thread);
            }
            s5iVar = s5iVar.b;
        }
        do {
            bihVar2 = taiVar.b;
        } while (!h8iVar.c(taiVar, bihVar2, bih.d));
        while (true) {
            bihVar3 = bihVar;
            bihVar = bihVar2;
            if (bihVar == null) {
                break;
            }
            bihVar2 = bihVar.c;
            bihVar.c = bihVar3;
        }
        while (bihVar3 != null) {
            Runnable runnable = bihVar3.a;
            bih bihVar4 = bihVar3.c;
            f(runnable, bihVar3.b);
            bihVar3 = bihVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof gzg)) {
            if (!(obj instanceof xbh)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((xbh) obj).a);
        }
        CancellationException cancellationException = ((gzg) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return nu8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        bih bihVar = this.b;
        bih bihVar2 = bih.d;
        if (bihVar != bihVar2) {
            bih bihVar3 = new bih(runnable, executor);
            do {
                bihVar3.c = bihVar;
                if (f.c(this, bihVar, bihVar3)) {
                    return;
                }
                bihVar = this.b;
            } while (bihVar != bihVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        gzg gzgVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                gzgVar = new gzg(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                gzgVar = gzg.b;
            } else {
                gzgVar = gzg.c;
            }
            if (f.d(this, obj, gzgVar)) {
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

    public final void g(s5i s5iVar) {
        s5iVar.a = null;
        while (true) {
            s5i s5iVar2 = this.c;
            if (s5iVar2 != s5i.c) {
                s5i s5iVar3 = null;
                while (s5iVar2 != null) {
                    s5i s5iVar4 = s5iVar2.b;
                    if (s5iVar2.a != null) {
                        s5iVar3 = s5iVar2;
                    } else if (s5iVar3 != null) {
                        s5iVar3.b = s5iVar4;
                        if (s5iVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, s5iVar2, s5iVar4)) {
                    }
                    s5iVar2 = s5iVar4;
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
                s5i s5iVar = this.c;
                s5i s5iVar2 = s5i.c;
                if (s5iVar != s5iVar2) {
                    s5i s5iVar3 = new s5i();
                    do {
                        h8i h8iVar = f;
                        h8iVar.a(s5iVar3, s5iVar);
                        if (h8iVar.e(this, s5iVar, s5iVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(s5iVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(s5iVar3);
                        } else {
                            s5iVar = this.c;
                        }
                    } while (s5iVar != s5iVar2);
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
            String taiVar = toString();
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
                    concat = nu8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zt6.o(str, " for ", taiVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof gzg;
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
        if (this.a instanceof gzg) {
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
                nu8.A("PENDING, info=[", concat, "]", sb);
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
            s5i s5iVar = this.c;
            s5i s5iVar2 = s5i.c;
            if (s5iVar != s5iVar2) {
                s5i s5iVar3 = new s5i();
                do {
                    h8i h8iVar = f;
                    h8iVar.a(s5iVar3, s5iVar);
                    if (h8iVar.e(this, s5iVar, s5iVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(s5iVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    s5iVar = this.c;
                } while (s5iVar != s5iVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
