package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class dnf implements vb6 {
    public static final boolean d;
    public static final Logger e;
    public static final tff f;
    public static final Object h;
    public volatile Object a;
    public volatile xmf b;
    public volatile bnf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        ymf ymfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(dnf.class.getName());
        try {
            th = null;
            th2 = null;
            ymfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                ymfVar = new ymf(AtomicReferenceFieldUpdater.newUpdater(bnf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bnf.class, bnf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dnf.class, bnf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(dnf.class, xmf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dnf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                ymfVar = new Object();
            }
        }
        f = ymfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(dnf dnfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = dnfVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(dnf dnfVar) {
        for (bnf b = f.b(dnfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        dnfVar.d();
        xmf a = f.a(dnfVar);
        xmf xmfVar = null;
        while (a != null) {
            xmf xmfVar2 = a.c;
            a.c = xmfVar;
            xmfVar = a;
            a = xmfVar2;
        }
        while (xmfVar != null) {
            Runnable runnable = xmfVar.a;
            xmf xmfVar3 = xmfVar.c;
            runnable.getClass();
            Executor executor = xmfVar.b;
            executor.getClass();
            h(runnable, executor);
            xmfVar = xmfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof vmf)) {
            if (!(obj instanceof wmf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((wmf) obj).a);
        }
        RuntimeException runtimeException = ((vmf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return op8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        xmf xmfVar;
        xmf xmfVar2 = xmf.d;
        if (!isDone() && (xmfVar = this.b) != xmfVar2) {
            xmf xmfVar3 = new xmf(runnable, executor);
            do {
                xmfVar3.c = xmfVar;
                if (f.e(this, xmfVar, xmfVar3)) {
                    return;
                }
                xmfVar = this.b;
            } while (xmfVar != xmfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        vmf vmfVar;
        vmf vmfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                vmfVar2 = new vmf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    vmfVar = vmf.c;
                } else {
                    vmfVar = vmf.d;
                }
                vmfVar2 = vmfVar;
                vmfVar2.getClass();
            }
            if (f.f(this, obj, vmfVar2)) {
                g(this);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override
    public final java.lang.Object get(long r18, java.util.concurrent.TimeUnit r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dnf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(bnf bnfVar) {
        bnfVar.a = null;
        while (true) {
            bnf bnfVar2 = this.c;
            if (bnfVar2 != bnf.c) {
                bnf bnfVar3 = null;
                while (bnfVar2 != null) {
                    bnf bnfVar4 = bnfVar2.b;
                    if (bnfVar2.a != null) {
                        bnfVar3 = bnfVar2;
                    } else if (bnfVar3 != null) {
                        bnfVar3.b = bnfVar4;
                        if (bnfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, bnfVar2, bnfVar4)) {
                    }
                    bnfVar2 = bnfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof vmf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dnf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        bnf bnfVar = bnf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            bnf bnfVar2 = this.c;
            if (bnfVar2 != bnfVar) {
                bnf bnfVar3 = new bnf();
                do {
                    tff tffVar = f;
                    tffVar.c(bnfVar3, bnfVar2);
                    if (tffVar.g(this, bnfVar2, bnfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(bnfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    bnfVar2 = this.c;
                } while (bnfVar2 != bnfVar);
                Object obj3 = this.a;
                obj3.getClass();
                return j(obj3);
            }
            Object obj32 = this.a;
            obj32.getClass();
            return j(obj32);
        }
        throw new InterruptedException();
    }
}
