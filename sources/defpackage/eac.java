package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class eac extends AtomicReference implements Runnable {
    public static final sv d = new sv((byte) 8);
    public static final sv e = new sv((byte) 8);
    public static final sv f = new sv((byte) 16);
    public static final sv h = new sv((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public eac(jmf jmfVar, Callable callable) {
        this.c = jmfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        wt5 wt5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof wt5;
            sv svVar = e;
            if (!z2) {
                if (runnable != svVar) {
                    break;
                }
            } else {
                wt5Var = (wt5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == svVar || compareAndSet(runnable, svVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(wt5Var);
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
        olf olfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof olf;
            sv svVar = h;
            if (!z2) {
                if (runnable != svVar) {
                    break;
                }
            } else {
                olfVar = (olf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == svVar || compareAndSet(runnable, svVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(olfVar);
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
                fac facVar = (fac) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = facVar.isDone();
                    sv svVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, svVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    facVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, svVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    facVar.l(null);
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
                jmf jmfVar = (jmf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = jmfVar.isDone();
                    sv svVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, svVar2)) {
                                    b(currentThread2);
                                }
                                if (alf.f.f(jmfVar, null, new tkf(th2))) {
                                    alf.g(jmfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, svVar2)) {
                                    b(currentThread2);
                                }
                                if (alf.f.f(jmfVar, null, alf.h)) {
                                    alf.g(jmfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, svVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = alf.h;
                        }
                        if (alf.f.f(jmfVar, null, call)) {
                            alf.g(jmfVar);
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
                } else if (runnable instanceof wt5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = b00.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof olf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = uv6.o("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return uv6.o(str, ", ", callable.toString());
        }
    }

    public eac(fac facVar, Callable callable) {
        this.c = facVar;
        callable.getClass();
        this.b = callable;
    }
}
