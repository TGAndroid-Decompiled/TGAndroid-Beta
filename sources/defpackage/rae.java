package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class rae extends AtomicReference implements Runnable {
    public static final px d = new px((byte) 8);
    public static final px e = new px((byte) 8);
    public static final px f = new px((byte) 16);
    public static final px h = new px((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public rae(woh wohVar, Callable callable) {
        this.c = wohVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        h46 h46Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof h46;
            px pxVar = e;
            if (!z2) {
                if (runnable != pxVar) {
                    break;
                }
            } else {
                h46Var = (h46) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pxVar || compareAndSet(runnable, pxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(h46Var);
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
        boh bohVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof boh;
            px pxVar = h;
            if (!z2) {
                if (runnable != pxVar) {
                    break;
                }
            } else {
                bohVar = (boh) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pxVar || compareAndSet(runnable, pxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(bohVar);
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
                sae saeVar = (sae) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = saeVar.isDone();
                    px pxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, pxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    saeVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, pxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    saeVar.l(null);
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
                woh wohVar = (woh) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = wohVar.isDone();
                    px pxVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, pxVar2)) {
                                    b(currentThread2);
                                }
                                if (nnh.f.f(wohVar, null, new gnh(th2))) {
                                    nnh.g(wohVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, pxVar2)) {
                                    b(currentThread2);
                                }
                                if (nnh.f.f(wohVar, null, nnh.h)) {
                                    nnh.g(wohVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, pxVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = nnh.h;
                        }
                        if (nnh.f.f(wohVar, null, call)) {
                            nnh.g(wohVar);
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
                } else if (runnable instanceof h46) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = w50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof boh) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = qz6.n("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return qz6.n(str, ", ", callable.toString());
        }
    }

    public rae(sae saeVar, Callable callable) {
        this.c = saeVar;
        callable.getClass();
        this.b = callable;
    }
}
