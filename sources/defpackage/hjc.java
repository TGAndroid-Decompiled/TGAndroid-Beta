package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class hjc extends AtomicReference implements Runnable {
    public static final pw d = new pw((byte) 8);
    public static final pw e = new pw((byte) 8);
    public static final pw f = new pw((byte) 16);
    public static final pw h = new pw((byte) 16);
    public final byte a = 1;
    public final Callable b;
    public final Object c;

    public hjc(gwf gwfVar, Callable callable) {
        this.c = gwfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        qy5 qy5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof qy5;
            pw pwVar = e;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                qy5Var = (qy5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(qy5Var);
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
        lvf lvfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof lvf;
            pw pwVar = h;
            if (!z2) {
                if (runnable != pwVar) {
                    break;
                }
            } else {
                lvfVar = (lvf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == pwVar || compareAndSet(runnable, pwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(lvfVar);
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
                ijc ijcVar = (ijc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = ijcVar.isDone();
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
                                    ijcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, pwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    ijcVar.l(null);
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
                gwf gwfVar = (gwf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = gwfVar.isDone();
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
                                if (xuf.f.f(gwfVar, null, new quf(th2))) {
                                    xuf.g(gwfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, pwVar2)) {
                                    b(currentThread2);
                                }
                                if (xuf.f.f(gwfVar, null, xuf.h)) {
                                    xuf.g(gwfVar);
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
                            call = xuf.h;
                        }
                        if (xuf.f.f(gwfVar, null, call)) {
                            xuf.g(gwfVar);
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
                } else if (runnable instanceof qy5) {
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
                } else if (runnable2 instanceof lvf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = ho4.x("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return ho4.x(str, ", ", callable.toString());
        }
    }

    public hjc(ijc ijcVar, Callable callable) {
        this.c = ijcVar;
        callable.getClass();
        this.b = callable;
    }
}
