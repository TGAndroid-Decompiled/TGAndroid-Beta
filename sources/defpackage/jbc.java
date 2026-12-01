package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class jbc extends AtomicReference implements Runnable {
    public static final rv d = new rv((byte) 8);
    public static final rv e = new rv((byte) 8);
    public static final rv f = new rv((byte) 16);
    public static final rv h = new rv((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public jbc(lnf lnfVar, Callable callable) {
        this.c = lnfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        uu5 uu5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof uu5;
            rv rvVar = e;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                uu5Var = (uu5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(uu5Var);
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
        qmf qmfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof qmf;
            rv rvVar = h;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                qmfVar = (qmf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(qmfVar);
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
                kbc kbcVar = (kbc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = kbcVar.isDone();
                    rv rvVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    kbcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    kbcVar.l(null);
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
                lnf lnfVar = (lnf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = lnfVar.isDone();
                    rv rvVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (cmf.f.f(lnfVar, null, new vlf(th2))) {
                                    cmf.g(lnfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (cmf.f.f(lnfVar, null, cmf.h)) {
                                    cmf.g(lnfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, rvVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = cmf.h;
                        }
                        if (cmf.f.f(lnfVar, null, call)) {
                            cmf.g(lnfVar);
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
                } else if (runnable instanceof uu5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = m00.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof qmf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = sw6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return sw6.o(str, ", ", callable.toString());
        }
    }

    public jbc(kbc kbcVar, Callable callable) {
        this.c = kbcVar;
        callable.getClass();
        this.b = callable;
    }
}
