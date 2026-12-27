package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class j23 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(j23.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(j23.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(j23.class, "_isTerminated$volatile");
    public static final dy2 w = new dy2("NOT_IN_STACK", (byte) 3);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final rb5 e;
    public final rb5 f;
    public final xu9 h;
    private volatile long parkedWorkersStack$volatile;

    public j23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new zq6();
                        this.f = new zq6();
                        this.h = new xu9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    oga.p(g19.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                oga.p(kl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            oga.p(w50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        oga.p(kl4.p(i, "Core pool size ", " should be at least 1"));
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
                h23 h23Var = new h23(this, i3);
                this.h.c(i3, h23Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    h23Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        jnd mndVar;
        long j;
        h23 h23Var;
        boolean a;
        i23 i23Var;
        nnd.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof jnd) {
            mndVar = (jnd) runnable;
            mndVar.a = nanoTime;
            mndVar.b = z;
        } else {
            mndVar = new mnd(nanoTime, z, runnable);
        }
        boolean z2 = mndVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof h23) {
            h23Var = (h23) currentThread;
        } else {
            h23Var = null;
        }
        if (h23Var == null || h23Var.n != this) {
            h23Var = null;
        }
        if (h23Var != null && (i23Var = h23Var.c) != i23.e && (mndVar.b || i23Var != i23.b)) {
            h23Var.h = true;
            oaf oafVar = h23Var.a;
            oafVar.getClass();
            mndVar = (jnd) cz.a(oaf.f, oafVar, mndVar);
            if (mndVar != null) {
                AtomicReferenceArray atomicReferenceArray = oafVar.a;
                if (oafVar.a() != 127) {
                    if (mndVar.b) {
                        oaf.c.incrementAndGet(oafVar);
                    }
                    int intVolatile = cz.a.getIntVolatile(oafVar, oaf.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, mndVar);
                    oaf.b.incrementAndGet(oafVar);
                }
            }
            mndVar = null;
        }
        if (mndVar != null) {
            if (mndVar.b) {
                a = this.f.a(mndVar);
            } else {
                a = this.e.a(mndVar);
            }
            if (!a) {
                throw new RejectedExecutionException(w50.k(new StringBuilder(), this.d, " was terminated"));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j23.close():void");
    }

    public final void d(h23 h23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = h23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            h23 h23Var2 = (h23) c;
                            int b = h23Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = h23Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                j23 j23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(j23Var, j, j2 | i3)) {
                    return;
                }
                this = j23Var;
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
        j23 j23Var;
        dy2 dy2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            h23 h23Var = (h23) this.h.b((int) (2097151 & j));
            if (h23Var == null) {
                h23Var = null;
                j23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = h23Var.c();
                while (true) {
                    dy2Var = w;
                    if (c == dy2Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        h23 h23Var2 = (h23) c;
                        i = h23Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = h23Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    j23 j23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(j23Var2, j, j2 | i);
                    j23Var = j23Var2;
                    if (compareAndSet) {
                        h23Var.g(dy2Var);
                    }
                    this = j23Var;
                } else {
                    continue;
                }
            }
            if (h23Var == null) {
                return false;
            }
            if (h23.r.compareAndSet(h23Var, -1, 0)) {
                LockSupport.unpark(h23Var);
                return true;
            }
            this = j23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        xu9 xu9Var = this.h;
        int a = xu9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            h23 h23Var = (h23) xu9Var.b(i6);
            if (h23Var != null) {
                oaf oafVar = h23Var.a;
                oafVar.getClass();
                Object objectVolatile = cz.a.getObjectVolatile(oafVar, oaf.f);
                int a2 = oafVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = h23Var.c.ordinal();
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
        sb4.append(ie3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        sw2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        sw2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        sw2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
