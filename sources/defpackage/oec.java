package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class oec extends AtomicReference implements Runnable {
    public static final ow d = new ow((byte) 8);
    public static final ow e = new ow((byte) 8);
    public static final ow f = new ow((byte) 16);
    public static final ow h = new ow((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public oec(rqf rqfVar, Callable callable) {
        this.c = rqfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        ex5 ex5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ex5;
            ow owVar = e;
            if (!z2) {
                if (runnable != owVar) {
                    break;
                }
            } else {
                ex5Var = (ex5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == owVar || compareAndSet(runnable, owVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(ex5Var);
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
        wpf wpfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof wpf;
            ow owVar = h;
            if (!z2) {
                if (runnable != owVar) {
                    break;
                }
            } else {
                wpfVar = (wpf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == owVar || compareAndSet(runnable, owVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(wpfVar);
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
                pec pecVar = (pec) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = pecVar.isDone();
                    ow owVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, owVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    pecVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, owVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    pecVar.l(null);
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
                rqf rqfVar = (rqf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = rqfVar.isDone();
                    ow owVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, owVar2)) {
                                    b(currentThread2);
                                }
                                if (ipf.f.f(rqfVar, null, new bpf(th2))) {
                                    ipf.g(rqfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, owVar2)) {
                                    b(currentThread2);
                                }
                                if (ipf.f.f(rqfVar, null, ipf.h)) {
                                    ipf.g(rqfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, owVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = ipf.h;
                        }
                        if (ipf.f.f(rqfVar, null, call)) {
                            ipf.g(rqfVar);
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
                } else if (runnable instanceof ex5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = j10.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof wpf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = ah4.y("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return ah4.y(str, ", ", callable.toString());
        }
    }

    public oec(pec pecVar, Callable callable) {
        this.c = pecVar;
        callable.getClass();
        this.b = callable;
    }
}
