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
public abstract class qpf implements qd6 {
    public static final boolean d;
    public static final Logger e;
    public static final nif f;
    public static final Object h;
    public volatile Object a;
    public volatile kpf b;
    public volatile opf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        lpf lpfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(qpf.class.getName());
        try {
            th = null;
            th2 = null;
            lpfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                lpfVar = new lpf(AtomicReferenceFieldUpdater.newUpdater(opf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(opf.class, opf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qpf.class, opf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(qpf.class, kpf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qpf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                lpfVar = new Object();
            }
        }
        f = lpfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(qpf qpfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = qpfVar.get();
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

    public static void g(qpf qpfVar) {
        for (opf b = f.b(qpfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        qpfVar.d();
        kpf a = f.a(qpfVar);
        kpf kpfVar = null;
        while (a != null) {
            kpf kpfVar2 = a.c;
            a.c = kpfVar;
            kpfVar = a;
            a = kpfVar2;
        }
        while (kpfVar != null) {
            Runnable runnable = kpfVar.a;
            kpf kpfVar3 = kpfVar.c;
            runnable.getClass();
            Executor executor = kpfVar.b;
            executor.getClass();
            h(runnable, executor);
            kpfVar = kpfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", bh4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof ipf)) {
            if (!(obj instanceof jpf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((jpf) obj).a);
        }
        RuntimeException runtimeException = ((ipf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return js8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        kpf kpfVar;
        kpf kpfVar2 = kpf.d;
        if (!isDone() && (kpfVar = this.b) != kpfVar2) {
            kpf kpfVar3 = new kpf(runnable, executor);
            do {
                kpfVar3.c = kpfVar;
                if (f.e(this, kpfVar, kpfVar3)) {
                    return;
                }
                kpfVar = this.b;
            } while (kpfVar != kpfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        ipf ipfVar;
        ipf ipfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                ipfVar2 = new ipf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    ipfVar = ipf.c;
                } else {
                    ipfVar = ipf.d;
                }
                ipfVar2 = ipfVar;
                ipfVar2.getClass();
            }
            if (f.f(this, obj, ipfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(opf opfVar) {
        opfVar.a = null;
        while (true) {
            opf opfVar2 = this.c;
            if (opfVar2 != opf.c) {
                opf opfVar3 = null;
                while (opfVar2 != null) {
                    opf opfVar4 = opfVar2.b;
                    if (opfVar2.a != null) {
                        opfVar3 = opfVar2;
                    } else if (opfVar3 != null) {
                        opfVar3.b = opfVar4;
                        if (opfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, opfVar2, opfVar4)) {
                    }
                    opfVar2 = opfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof ipf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qpf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        opf opfVar = opf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            opf opfVar2 = this.c;
            if (opfVar2 != opfVar) {
                opf opfVar3 = new opf();
                do {
                    nif nifVar = f;
                    nifVar.c(opfVar3, opfVar2);
                    if (nifVar.g(this, opfVar2, opfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(opfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    opfVar2 = this.c;
                } while (opfVar2 != opfVar);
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
