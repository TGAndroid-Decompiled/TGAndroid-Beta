package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class ipc extends AtomicReference implements Runnable {
    public static final rw d = new rw((byte) 8);
    public static final rw e = new rw((byte) 8);
    public static final rw f = new rw((byte) 16);
    public static final rw h = new rw((byte) 16);
    public final byte a = 1;
    public final Callable b;
    public final Object c;

    public ipc(e3g e3gVar, Callable callable) {
        this.c = e3gVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        i36 i36Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof i36;
            rw rwVar = e;
            if (!z2) {
                if (runnable != rwVar) {
                    break;
                }
            } else {
                i36Var = (i36) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rwVar || compareAndSet(runnable, rwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(i36Var);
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
        j2g j2gVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof j2g;
            rw rwVar = h;
            if (!z2) {
                if (runnable != rwVar) {
                    break;
                }
            } else {
                j2gVar = (j2g) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == rwVar || compareAndSet(runnable, rwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(j2gVar);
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
                jpc jpcVar = (jpc) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = jpcVar.isDone();
                    rw rwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, rwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    jpcVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, rwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    jpcVar.l(null);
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
                e3g e3gVar = (e3g) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = e3gVar.isDone();
                    rw rwVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, rwVar2)) {
                                    b(currentThread2);
                                }
                                if (v1g.f.f(e3gVar, null, new o1g(th2))) {
                                    v1g.g(e3gVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, rwVar2)) {
                                    b(currentThread2);
                                }
                                if (v1g.f.f(e3gVar, null, v1g.h)) {
                                    v1g.g(e3gVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, rwVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = v1g.h;
                        }
                        if (v1g.f.f(e3gVar, null, call)) {
                            v1g.g(e3gVar);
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
                } else if (runnable instanceof i36) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = y40.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof j2g) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = ny6.m("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return ny6.m(str, ", ", callable.toString());
        }
    }

    public ipc(jpc jpcVar, Callable callable) {
        this.c = jpcVar;
        callable.getClass();
        this.b = callable;
    }
}
