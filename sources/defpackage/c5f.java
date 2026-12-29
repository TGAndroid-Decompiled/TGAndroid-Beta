package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class c5f extends AtomicReference implements Runnable {
    public static final bx d = new bx((byte) 8);
    public static final bx e = new bx((byte) 8);
    public static final bx f = new bx((byte) 16);
    public static final bx h = new bx((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public c5f(yii yiiVar, Callable callable) {
        this.c = yiiVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        uy5 uy5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof uy5;
            bx bxVar = e;
            if (!z2) {
                if (runnable != bxVar) {
                    break;
                }
            } else {
                uy5Var = (uy5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == bxVar || compareAndSet(runnable, bxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(uy5Var);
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
        dii diiVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof dii;
            bx bxVar = h;
            if (!z2) {
                if (runnable != bxVar) {
                    break;
                }
            } else {
                diiVar = (dii) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == bxVar || compareAndSet(runnable, bxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(diiVar);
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
                d5f d5fVar = (d5f) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = d5fVar.isDone();
                    bx bxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, bxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    d5fVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, bxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    d5fVar.l(null);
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
                yii yiiVar = (yii) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = yiiVar.isDone();
                    bx bxVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, bxVar2)) {
                                    b(currentThread2);
                                }
                                if (phi.f.f(yiiVar, null, new ihi(th2))) {
                                    phi.g(yiiVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, bxVar2)) {
                                    b(currentThread2);
                                }
                                if (phi.f.f(yiiVar, null, phi.h)) {
                                    phi.g(yiiVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, bxVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = phi.h;
                        }
                        if (phi.f.f(yiiVar, null, call)) {
                            phi.g(yiiVar);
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
                } else if (runnable instanceof uy5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = h50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof dii) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = zt6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return zt6.o(str, ", ", callable.toString());
        }
    }

    public c5f(d5f d5fVar, Callable callable) {
        this.c = d5fVar;
        callable.getClass();
        this.b = callable;
    }
}
