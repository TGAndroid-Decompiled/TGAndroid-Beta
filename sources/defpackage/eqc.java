package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class eqc extends AtomicReference implements Runnable {
    public static final rx d = new rx((byte) 8);
    public static final rx e = new rx((byte) 8);
    public static final rx f = new rx((byte) 16);
    public static final rx h = new rx((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public eqc(h4g h4gVar, Callable callable) {
        this.c = h4gVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        m46 m46Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof m46;
            rx rxVar = e;
            if (!z2) {
                if (runnable != rxVar) {
                    break;
                }
            } else {
                m46Var = (m46) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rxVar || compareAndSet(runnable, rxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(m46Var);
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
        m3g m3gVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof m3g;
            rx rxVar = h;
            if (!z2) {
                if (runnable != rxVar) {
                    break;
                }
            } else {
                m3gVar = (m3g) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rxVar || compareAndSet(runnable, rxVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(m3gVar);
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
                fqc fqcVar = (fqc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = fqcVar.isDone();
                    rx rxVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, rxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    fqcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rxVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    fqcVar.l(null);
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
                h4g h4gVar = (h4g) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = h4gVar.isDone();
                    rx rxVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, rxVar2)) {
                                    b(currentThread2);
                                }
                                if (y2g.f.f(h4gVar, null, new r2g(th2))) {
                                    y2g.g(h4gVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rxVar2)) {
                                    b(currentThread2);
                                }
                                if (y2g.f.f(h4gVar, null, y2g.h)) {
                                    y2g.g(h4gVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, rxVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = y2g.h;
                        }
                        if (y2g.f.f(h4gVar, null, call)) {
                            y2g.g(h4gVar);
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
                } else if (runnable instanceof m46) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = y50.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof m3g) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = jz6.n("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return jz6.n(str, ", ", callable.toString());
        }
    }

    public eqc(fqc fqcVar, Callable callable) {
        this.c = fqcVar;
        callable.getClass();
        this.b = callable;
    }
}
