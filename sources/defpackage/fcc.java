package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class fcc extends AtomicReference implements Runnable {
    public static final ew d = new ew((byte) 8);
    public static final ew e = new ew((byte) 8);
    public static final ew f = new ew((byte) 16);
    public static final ew h = new ew((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public fcc(mof mofVar, Callable callable) {
        this.c = mofVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        ov5 ov5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ov5;
            ew ewVar = e;
            if (!z2) {
                if (runnable != ewVar) {
                    break;
                }
            } else {
                ov5Var = (ov5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == ewVar || compareAndSet(runnable, ewVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(ov5Var);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        rnf rnfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof rnf;
            ew ewVar = h;
            if (!z2) {
                if (runnable != ewVar) {
                    break;
                }
            } else {
                rnfVar = (rnf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == ewVar || compareAndSet(runnable, ewVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(rnfVar);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override
    public final void run() {
        Object call;
        byte b = this.a;
        Callable callable = this.b;
        Object obj = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gcc gccVar = (gcc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = gccVar.isDone();
                    ew ewVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, ewVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    gccVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, ewVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    gccVar.l(null);
                                }
                            }
                        }
                    }
                    if (!isDone) {
                        return;
                    }
                    return;
                }
                return;
            default:
                mof mofVar = (mof) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = mofVar.isDone();
                    ew ewVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, ewVar2)) {
                                    b(currentThread2);
                                }
                                if (dnf.f.f(mofVar, null, new wmf(th2))) {
                                    dnf.g(mofVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, ewVar2)) {
                                    b(currentThread2);
                                }
                                if (dnf.f.f(mofVar, null, dnf.h)) {
                                    dnf.g(mofVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, ewVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = dnf.h;
                        }
                        if (dnf.f.f(mofVar, null, call)) {
                            dnf.g(mofVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final String toString() {
        byte b = this.a;
        Callable callable = this.b;
        String str = "running=[NOT STARTED YET]";
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == d) {
                    str = "running=[DONE]";
                } else if (runnable instanceof ov5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = z00.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof rnf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = jg4.y("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return jg4.y(str, ", ", callable.toString());
        }
    }

    public fcc(gcc gccVar, Callable callable) {
        this.c = gccVar;
        callable.getClass();
        this.b = callable;
    }
}
