package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class mbc extends AtomicReference implements Runnable {
    public static final rv d = new rv((byte) 8);
    public static final rv e = new rv((byte) 8);
    public static final rv f = new rv((byte) 16);
    public static final rv h = new rv((byte) 16);
    public final byte a = 1;
    public final Callable b;
    public final Object c;

    public mbc(mnf mnfVar, Callable callable) {
        this.c = mnfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        tu5 tu5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof tu5;
            rv rvVar = e;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                tu5Var = (tu5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(tu5Var);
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
        rmf rmfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof rmf;
            rv rvVar = h;
            if (!z2) {
                if (runnable != rvVar) {
                    break;
                }
            } else {
                rmfVar = (rmf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rvVar || compareAndSet(runnable, rvVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(rmfVar);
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
                nbc nbcVar = (nbc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = nbcVar.isDone();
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
                                    nbcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rvVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    nbcVar.l(null);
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
                mnf mnfVar = (mnf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = mnfVar.isDone();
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
                                if (dmf.f.f(mnfVar, null, new wlf(th2))) {
                                    dmf.g(mnfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rvVar2)) {
                                    b(currentThread2);
                                }
                                if (dmf.f.f(mnfVar, null, dmf.h)) {
                                    dmf.g(mnfVar);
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
                            call = dmf.h;
                        }
                        if (dmf.f.f(mnfVar, null, call)) {
                            dmf.g(mnfVar);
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
                } else if (runnable instanceof tu5) {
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
                } else if (runnable2 instanceof rmf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = rw6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return rw6.o(str, ", ", callable.toString());
        }
    }

    public mbc(nbc nbcVar, Callable callable) {
        this.c = nbcVar;
        callable.getClass();
        this.b = callable;
    }
}
