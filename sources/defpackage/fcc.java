package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class fcc extends AtomicReference implements Runnable {
    public static final fw d = new fw((byte) 8);
    public static final fw e = new fw((byte) 8);
    public static final fw f = new fw((byte) 16);
    public static final fw h = new fw((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public fcc(lof lofVar, Callable callable) {
        this.c = lofVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        pv5 pv5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof pv5;
            fw fwVar = e;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                pv5Var = (pv5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(pv5Var);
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
        qnf qnfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof qnf;
            fw fwVar = h;
            if (!z2) {
                if (runnable != fwVar) {
                    break;
                }
            } else {
                qnfVar = (qnf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == fwVar || compareAndSet(runnable, fwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(qnfVar);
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
                    fw fwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, fwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    gccVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, fwVar)) {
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
                lof lofVar = (lof) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = lofVar.isDone();
                    fw fwVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, fwVar2)) {
                                    b(currentThread2);
                                }
                                if (cnf.f.f(lofVar, null, new vmf(th2))) {
                                    cnf.g(lofVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, fwVar2)) {
                                    b(currentThread2);
                                }
                                if (cnf.f.f(lofVar, null, cnf.h)) {
                                    cnf.g(lofVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, fwVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = cnf.h;
                        }
                        if (cnf.f.f(lofVar, null, call)) {
                            cnf.g(lofVar);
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
                } else if (runnable instanceof pv5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = a10.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof qnf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = en4.x("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return en4.x(str, ", ", callable.toString());
        }
    }

    public fcc(gcc gccVar, Callable callable) {
        this.c = gccVar;
        callable.getClass();
        this.b = callable;
    }
}
