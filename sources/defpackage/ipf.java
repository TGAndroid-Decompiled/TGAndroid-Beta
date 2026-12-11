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
public abstract class ipf implements pd6 {
    public static final boolean d;
    public static final Logger e;
    public static final fif f;
    public static final Object h;
    public volatile Object a;
    public volatile cpf b;
    public volatile gpf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        dpf dpfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ipf.class.getName());
        try {
            th = null;
            th2 = null;
            dpfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                dpfVar = new dpf(AtomicReferenceFieldUpdater.newUpdater(gpf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gpf.class, gpf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, gpf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, cpf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                dpfVar = new Object();
            }
        }
        f = dpfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ipf ipfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ipfVar.get();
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

    public static void g(ipf ipfVar) {
        for (gpf b = f.b(ipfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ipfVar.d();
        cpf a = f.a(ipfVar);
        cpf cpfVar = null;
        while (a != null) {
            cpf cpfVar2 = a.c;
            a.c = cpfVar;
            cpfVar = a;
            a = cpfVar2;
        }
        while (cpfVar != null) {
            Runnable runnable = cpfVar.a;
            cpf cpfVar3 = cpfVar.c;
            runnable.getClass();
            Executor executor = cpfVar.b;
            executor.getClass();
            h(runnable, executor);
            cpfVar = cpfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ah4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof apf)) {
            if (!(obj instanceof bpf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((bpf) obj).a);
        }
        RuntimeException runtimeException = ((apf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return zr8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        cpf cpfVar;
        cpf cpfVar2 = cpf.d;
        if (!isDone() && (cpfVar = this.b) != cpfVar2) {
            cpf cpfVar3 = new cpf(runnable, executor);
            do {
                cpfVar3.c = cpfVar;
                if (f.e(this, cpfVar, cpfVar3)) {
                    return;
                }
                cpfVar = this.b;
            } while (cpfVar != cpfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        apf apfVar;
        apf apfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                apfVar2 = new apf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    apfVar = apf.c;
                } else {
                    apfVar = apf.d;
                }
                apfVar2 = apfVar;
                apfVar2.getClass();
            }
            if (f.f(this, obj, apfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ipf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(gpf gpfVar) {
        gpfVar.a = null;
        while (true) {
            gpf gpfVar2 = this.c;
            if (gpfVar2 != gpf.c) {
                gpf gpfVar3 = null;
                while (gpfVar2 != null) {
                    gpf gpfVar4 = gpfVar2.b;
                    if (gpfVar2.a != null) {
                        gpfVar3 = gpfVar2;
                    } else if (gpfVar3 != null) {
                        gpfVar3.b = gpfVar4;
                        if (gpfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, gpfVar2, gpfVar4)) {
                    }
                    gpfVar2 = gpfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof apf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ipf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        gpf gpfVar = gpf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            gpf gpfVar2 = this.c;
            if (gpfVar2 != gpfVar) {
                gpf gpfVar3 = new gpf();
                do {
                    fif fifVar = f;
                    fifVar.c(gpfVar3, gpfVar2);
                    if (fifVar.g(this, gpfVar2, gpfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(gpfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    gpfVar2 = this.c;
                } while (gpfVar2 != gpfVar);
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
