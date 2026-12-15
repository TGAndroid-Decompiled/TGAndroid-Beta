package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class sgc extends AtomicReference implements Runnable {
    public static final pw d = new pw((byte) 8);
    public static final pw e = new pw((byte) 8);
    public static final pw f = new pw((byte) 16);
    public static final pw h = new pw((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public sgc(ysf ysfVar, Callable callable) {
        this.c = ysfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        fy5 fy5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof fy5;
            pw pwVar = e;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                fy5Var = (fy5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(fy5Var);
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
        dsf dsfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof dsf;
            pw pwVar = h;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                dsfVar = (dsf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(dsfVar);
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
                tgc tgcVar = (tgc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = tgcVar.isDone();
                    pw pwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, pwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    tgcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, pwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    tgcVar.l(null);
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
                ysf ysfVar = (ysf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = ysfVar.isDone();
                    pw pwVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, pwVar2)) {
                                    b(currentThread2);
                                }
                                if (prf.f.f(ysfVar, null, new irf(th2))) {
                                    prf.g(ysfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, pwVar2)) {
                                    b(currentThread2);
                                }
                                if (prf.f.f(ysfVar, null, prf.h)) {
                                    prf.g(ysfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, pwVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = prf.h;
                        }
                        if (prf.f.f(ysfVar, null, call)) {
                            prf.g(ysfVar);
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
                } else if (runnable instanceof fy5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder m = o40.m(str, ", ");
                m.append(callable.toString());
                return m.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof dsf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = jo4.x("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return jo4.x(str, ", ", callable.toString());
        }
    }

    public sgc(tgc tgcVar, Callable callable) {
        this.c = tgcVar;
        callable.getClass();
        this.b = callable;
    }
}
