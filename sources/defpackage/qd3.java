package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public final class qd3 extends a84 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final qd3 w;
    public static final long x;

    static {
        Long l;
        ?? a84Var = new a84();
        w = a84Var;
        a84Var.h(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        long j2 = 0;
        if (j > 0) {
            if (j >= 9223372036854L) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = 1000000 * j;
            }
        }
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            x74 x74Var = new x74(j2 + nanoTime, p5cVar);
            q(nanoTime, x74Var);
            return x74Var;
        }
        return ew7.a;
    }

    @Override
    public final void k(Runnable runnable) {
        if (debugStatus != 4) {
            super.k(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override
    public final Thread n() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(w.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
            return thread;
        }
        return thread2;
    }

    @Override
    public final void p(long j, y74 y74Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void r() {
        boolean z;
        int i = debugStatus;
        if (i != 2 && i != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return;
        }
        debugStatus = 3;
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, a84.r, (Object) null);
        unsafe.putObjectVolatile(this, a84.h, (Object) null);
        notifyAll();
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean o;
        y3c.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i != 2 && i != 3) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    _thread = null;
                    r();
                    if (o()) {
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long i2 = i();
                        if (i2 == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = x + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                r();
                                if (o()) {
                                    return;
                                }
                            } else if (i2 > j2) {
                                i2 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (i2 > 0) {
                            int i3 = debugStatus;
                            if (i3 != 2 && i3 != 3) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                if (o) {
                                    return;
                                }
                            } else {
                                LockSupport.parkNanos(this, i2);
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            r();
            if (!o()) {
                n();
            }
        }
    }

    @Override
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override
    public final String toString() {
        return "DefaultExecutor";
    }
}
