package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public final class qf3 extends za4 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final qf3 w;
    public static final long x;

    static {
        Long l;
        ?? za4Var = new za4();
        w = za4Var;
        za4Var.i(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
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
            wa4 wa4Var = new wa4(j2 + nanoTime, ibcVar);
            s(nanoTime, wa4Var);
            return wa4Var;
        }
        return b18.a;
    }

    @Override
    public final void m(Runnable runnable) {
        if (debugStatus != 4) {
            super.m(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override
    public final Thread p() {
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
    public final void r(long j, xa4 xa4Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean q;
        t9c.a.set(this);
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
                    t();
                    if (q()) {
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long k = k();
                        if (k == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = x + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                t();
                                if (q()) {
                                    return;
                                }
                            } else if (k > j2) {
                                k = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (k > 0) {
                            int i2 = debugStatus;
                            if (i2 != 2 && i2 != 3) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                if (q) {
                                    return;
                                }
                            } else {
                                LockSupport.parkNanos(this, k);
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            t();
            if (!q()) {
                p();
            }
        }
    }

    @Override
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final synchronized void t() {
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
        Unsafe unsafe = ey.a;
        unsafe.putObjectVolatile(this, za4.r, (Object) null);
        unsafe.putObjectVolatile(this, za4.h, (Object) null);
        notifyAll();
    }

    @Override
    public final String toString() {
        return "DefaultExecutor";
    }
}
