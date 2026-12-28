package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class oz2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(oz2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(oz2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "_isTerminated$volatile");
    public static final lv2 w = new lv2("NOT_IN_STACK", (byte) 3);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final o75 e;
    public final o75 f;
    public final rl9 h;
    private volatile long parkedWorkersStack$volatile;

    public oz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new sk6();
                        this.f = new sk6();
                        this.h = new rl9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    t6a.o(vs8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                t6a.o(rh4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            t6a.o(h50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        t6a.o(rh4.p(i, "Core pool size ", " should be at least 1"));
        throw null;
    }

    public final int a() {
        boolean z;
        synchronized (this.h) {
            if (s.get(this) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.a) {
                return 0;
            }
            if (i >= this.b) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 > 0 && this.h.b(i3) == null) {
                mz2 mz2Var = new mz2(this, i3);
                this.h.c(i3, mz2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    mz2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        wee zeeVar;
        long j;
        mz2 mz2Var;
        boolean a;
        nz2 nz2Var;
        bfe.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof wee) {
            zeeVar = (wee) runnable;
            zeeVar.a = nanoTime;
            zeeVar.b = z;
        } else {
            zeeVar = new zee(nanoTime, z, runnable);
        }
        boolean z2 = zeeVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof mz2) {
            mz2Var = (mz2) currentThread;
        } else {
            mz2Var = null;
        }
        if (mz2Var == null || mz2Var.n != this) {
            mz2Var = null;
        }
        if (mz2Var != null && (nz2Var = mz2Var.c) != nz2.e && (zeeVar.b || nz2Var != nz2.b)) {
            mz2Var.h = true;
            y0g y0gVar = mz2Var.a;
            y0gVar.getClass();
            zeeVar = (wee) ny.a(y0g.f, y0gVar, zeeVar);
            if (zeeVar != null) {
                AtomicReferenceArray atomicReferenceArray = y0gVar.a;
                if (y0gVar.a() != 127) {
                    if (zeeVar.b) {
                        y0g.c.incrementAndGet(y0gVar);
                    }
                    int intVolatile = ny.a.getIntVolatile(y0gVar, y0g.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, zeeVar);
                    y0g.b.incrementAndGet(y0gVar);
                }
            }
            zeeVar = null;
        }
        if (zeeVar != null) {
            if (zeeVar.b) {
                a = this.f.a(zeeVar);
            } else {
                a = this.e.a(zeeVar);
            }
            if (!a) {
                throw new RejectedExecutionException(h50.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (!f() && !e(j)) {
                f();
            }
        } else if (f() || e(atomicLongFieldUpdater.get(this))) {
        } else {
            f();
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz2.close():void");
    }

    public final void d(mz2 mz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = mz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            mz2 mz2Var2 = (mz2) c;
                            int b = mz2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = mz2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                oz2 oz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(oz2Var, j, j2 | i3)) {
                    return;
                }
                this = oz2Var;
            }
        }
    }

    public final boolean e(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int a = a();
            if (a == 1 && i2 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final boolean f() {
        oz2 oz2Var;
        lv2 lv2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            mz2 mz2Var = (mz2) this.h.b((int) (2097151 & j));
            if (mz2Var == null) {
                mz2Var = null;
                oz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = mz2Var.c();
                while (true) {
                    lv2Var = w;
                    if (c == lv2Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        mz2 mz2Var2 = (mz2) c;
                        i = mz2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = mz2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    oz2 oz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(oz2Var2, j, j2 | i);
                    oz2Var = oz2Var2;
                    if (compareAndSet) {
                        mz2Var.g(lv2Var);
                    }
                    this = oz2Var;
                } else {
                    continue;
                }
            }
            if (mz2Var == null) {
                return false;
            }
            if (mz2.r.compareAndSet(mz2Var, -1, 0)) {
                LockSupport.unpark(mz2Var);
                return true;
            }
            this = oz2Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        rl9 rl9Var = this.h;
        int a = rl9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            mz2 mz2Var = (mz2) rl9Var.b(i6);
            if (mz2Var != null) {
                y0g y0gVar = mz2Var.a;
                y0gVar.getClass();
                Object objectVolatile = ny.a.getObjectVolatile(y0gVar, y0g.f);
                int a2 = y0gVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = mz2Var.c.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal == 4) {
                                    i5++;
                                } else {
                                    throw new RuntimeException();
                                }
                            } else {
                                i4++;
                                if (a2 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(a2);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        i2++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(a2);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(a2);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(lb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        du2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        du2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        du2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
