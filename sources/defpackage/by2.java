package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class by2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(by2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(by2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(by2.class, "_isTerminated$volatile");
    public static final xt2 w = new xt2("NOT_IN_STACK", (byte) 4);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final v45 e;
    public final v45 f;
    public final xh9 h;
    private volatile long parkedWorkersStack$volatile;

    public by2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new wh6();
                        this.f = new wh6();
                        this.h = new xh9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    qba.n(qp8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                qba.n(of4.q(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            qba.n(c50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        qba.n(of4.q(i, "Core pool size ", " should be at least 1"));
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
                zx2 zx2Var = new zx2(this, i3);
                this.h.c(i3, zx2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    zx2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        vqe yqeVar;
        long j;
        zx2 zx2Var;
        boolean a;
        ay2 ay2Var;
        zqe.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof vqe) {
            yqeVar = (vqe) runnable;
            yqeVar.a = nanoTime;
            yqeVar.b = z;
        } else {
            yqeVar = new yqe(nanoTime, z, runnable);
        }
        boolean z2 = yqeVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof zx2) {
            zx2Var = (zx2) currentThread;
        } else {
            zx2Var = null;
        }
        if (zx2Var == null || zx2Var.n != this) {
            zx2Var = null;
        }
        if (zx2Var != null && (ay2Var = zx2Var.c) != ay2.e && (yqeVar.b || ay2Var != ay2.b)) {
            zx2Var.h = true;
            icg icgVar = zx2Var.a;
            icgVar.getClass();
            yqeVar = (vqe) jy.a(icg.f, icgVar, yqeVar);
            if (yqeVar != null) {
                AtomicReferenceArray atomicReferenceArray = icgVar.a;
                if (icgVar.a() != 127) {
                    if (yqeVar.b) {
                        icg.c.incrementAndGet(icgVar);
                    }
                    int intVolatile = jy.a.getIntVolatile(icgVar, icg.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, yqeVar);
                    icg.b.incrementAndGet(icgVar);
                }
            }
            yqeVar = null;
        }
        if (yqeVar != null) {
            if (yqeVar.b) {
                a = this.f.a(yqeVar);
            } else {
                a = this.e.a(yqeVar);
            }
            if (!a) {
                throw new RejectedExecutionException(c50.k(new StringBuilder(), this.d, " was terminated"));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by2.close():void");
    }

    public final void d(zx2 zx2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = zx2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            zx2 zx2Var2 = (zx2) c;
                            int b = zx2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = zx2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                by2 by2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(by2Var, j, j2 | i3)) {
                    return;
                }
                this = by2Var;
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
        by2 by2Var;
        xt2 xt2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            zx2 zx2Var = (zx2) this.h.b((int) (2097151 & j));
            if (zx2Var == null) {
                zx2Var = null;
                by2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = zx2Var.c();
                while (true) {
                    xt2Var = w;
                    if (c == xt2Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        zx2 zx2Var2 = (zx2) c;
                        i = zx2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = zx2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    by2 by2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(by2Var2, j, j2 | i);
                    by2Var = by2Var2;
                    if (compareAndSet) {
                        zx2Var.g(xt2Var);
                    }
                    this = by2Var;
                } else {
                    continue;
                }
            }
            if (zx2Var == null) {
                return false;
            }
            if (zx2.r.compareAndSet(zx2Var, -1, 0)) {
                LockSupport.unpark(zx2Var);
                return true;
            }
            this = by2Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        xh9 xh9Var = this.h;
        int a = xh9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            zx2 zx2Var = (zx2) xh9Var.b(i6);
            if (zx2Var != null) {
                icg icgVar = zx2Var.a;
                icgVar.getClass();
                Object objectVolatile = jy.a.getObjectVolatile(icgVar, icg.f);
                int a2 = icgVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = zx2Var.c.ordinal();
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
        sb4.append(x93.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        os2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        os2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        os2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
