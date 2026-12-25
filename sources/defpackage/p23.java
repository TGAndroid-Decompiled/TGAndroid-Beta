package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class p23 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(p23.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(p23.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(p23.class, "_isTerminated$volatile");
    public static final a36 w = new a36("NOT_IN_STACK", (byte) 2);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final ub5 e;
    public final ub5 f;
    public final cu9 h;
    private volatile long parkedWorkersStack$volatile;

    public p23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new dr6();
                        this.f = new dr6();
                        this.h = new cu9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    wfa.n(k09.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                wfa.n(pl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            wfa.n(y50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        wfa.n(pl4.p(i, "Core pool size ", " should be at least 1"));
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
                n23 n23Var = new n23(this, i3);
                this.h.c(i3, n23Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    n23Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        y2c b3cVar;
        long j;
        n23 n23Var;
        boolean a;
        o23 o23Var;
        c3c.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof y2c) {
            b3cVar = (y2c) runnable;
            b3cVar.a = nanoTime;
            b3cVar.b = z;
        } else {
            b3cVar = new b3c(nanoTime, z, runnable);
        }
        boolean z2 = b3cVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof n23) {
            n23Var = (n23) currentThread;
        } else {
            n23Var = null;
        }
        if (n23Var == null || n23Var.n != this) {
            n23Var = null;
        }
        if (n23Var != null && (o23Var = n23Var.c) != o23.e && (b3cVar.b || o23Var != o23.b)) {
            n23Var.h = true;
            aqd aqdVar = n23Var.a;
            aqdVar.getClass();
            b3cVar = (y2c) ez.a(aqd.f, aqdVar, b3cVar);
            if (b3cVar != null) {
                AtomicReferenceArray atomicReferenceArray = aqdVar.a;
                if (aqdVar.a() != 127) {
                    if (b3cVar.b) {
                        aqd.c.incrementAndGet(aqdVar);
                    }
                    int intVolatile = ez.a.getIntVolatile(aqdVar, aqd.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, b3cVar);
                    aqd.b.incrementAndGet(aqdVar);
                }
            }
            b3cVar = null;
        }
        if (b3cVar != null) {
            if (b3cVar.b) {
                a = this.f.a(b3cVar);
            } else {
                a = this.e.a(b3cVar);
            }
            if (!a) {
                throw new RejectedExecutionException(y50.k(new StringBuilder(), this.d, " was terminated"));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p23.close():void");
    }

    public final void d(n23 n23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = n23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            n23 n23Var2 = (n23) c;
                            int b = n23Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = n23Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                p23 p23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(p23Var, j, j2 | i3)) {
                    return;
                }
                this = p23Var;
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
        p23 p23Var;
        a36 a36Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            n23 n23Var = (n23) this.h.b((int) (2097151 & j));
            if (n23Var == null) {
                n23Var = null;
                p23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = n23Var.c();
                while (true) {
                    a36Var = w;
                    if (c == a36Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        n23 n23Var2 = (n23) c;
                        i = n23Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = n23Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    p23 p23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(p23Var2, j, j2 | i);
                    p23Var = p23Var2;
                    if (compareAndSet) {
                        n23Var.g(a36Var);
                    }
                    this = p23Var;
                } else {
                    continue;
                }
            }
            if (n23Var == null) {
                return false;
            }
            if (n23.r.compareAndSet(n23Var, -1, 0)) {
                LockSupport.unpark(n23Var);
                return true;
            }
            this = p23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        cu9 cu9Var = this.h;
        int a = cu9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            n23 n23Var = (n23) cu9Var.b(i6);
            if (n23Var != null) {
                aqd aqdVar = n23Var.a;
                aqdVar.getClass();
                Object objectVolatile = ez.a.getObjectVolatile(aqdVar, aqd.f);
                int a2 = aqdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = n23Var.c.ordinal();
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
        sb4.append(oe3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        yw2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        yw2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        yw2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
