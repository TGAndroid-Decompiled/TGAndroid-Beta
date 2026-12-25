package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public final class sg3 extends ec4 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final sg3 w;
    public static final long x;

    static {
        Long l;
        ?? ec4Var = new ec4();
        w = ec4Var;
        ec4Var.j(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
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
            bc4 bc4Var = new bc4(j2 + nanoTime, dccVar);
            t(nanoTime, bc4Var);
            return bc4Var;
        }
        return c28.a;
    }

    @Override
    public final void n(Runnable runnable) {
        if (debugStatus != 4) {
            super.n(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override
    public final Thread q() {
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
    public final void run() {
        boolean z;
        boolean z2;
        boolean r;
        mac.a.set(this);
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
                    u();
                    if (r()) {
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long l = l();
                        if (l == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = x + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                u();
                                if (r()) {
                                    return;
                                }
                            } else if (l > j2) {
                                l = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (l > 0) {
                            int i2 = debugStatus;
                            if (i2 != 2 && i2 != 3) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                if (r) {
                                    return;
                                }
                            } else {
                                LockSupport.parkNanos(this, l);
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            u();
            if (!r()) {
                q();
            }
        }
    }

    @Override
    public final void s(long j, cc4 cc4Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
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

    public final synchronized void u() {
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
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(this, ec4.r, (Object) null);
        unsafe.putObjectVolatile(this, ec4.h, (Object) null);
        notifyAll();
    }
}
