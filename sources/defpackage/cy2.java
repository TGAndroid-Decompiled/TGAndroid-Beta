package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class cy2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(cy2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(cy2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(cy2.class, "_isTerminated$volatile");
    public static final px5 w = new px5("NOT_IN_STACK", (byte) 1);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final z05 e;
    public final z05 f;
    public final ag9 h;
    private volatile long parkedWorkersStack$volatile;

    public cy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new af6();
                        this.f = new af6();
                        this.h = new ag9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    p0b.a(km8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                p0b.a(me4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            p0b.a(b00.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        p0b.a(me4.n(i, "Core pool size ", " should be at least 1"));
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
                ay2 ay2Var = new ay2(this, i3);
                this.h.c(i3, ay2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    ay2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        kmb nmbVar;
        long j;
        ay2 ay2Var;
        boolean a;
        by2 by2Var;
        omb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof kmb) {
            nmbVar = (kmb) runnable;
            nmbVar.a = nanoTime;
            nmbVar.b = z;
        } else {
            nmbVar = new nmb(nanoTime, z, runnable);
        }
        boolean z2 = nmbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof ay2) {
            ay2Var = (ay2) currentThread;
        } else {
            ay2Var = null;
        }
        if (ay2Var == null || ay2Var.n != this) {
            ay2Var = null;
        }
        if (ay2Var != null && (by2Var = ay2Var.c) != by2.e && (nmbVar.b || by2Var != by2.b)) {
            ay2Var.h = true;
            c6d c6dVar = ay2Var.a;
            c6dVar.getClass();
            nmbVar = (kmb) ex.a(c6d.f, c6dVar, nmbVar);
            if (nmbVar != null) {
                AtomicReferenceArray atomicReferenceArray = c6dVar.a;
                if (c6dVar.a() != 127) {
                    if (nmbVar.b) {
                        c6d.c.incrementAndGet(c6dVar);
                    }
                    int intVolatile = ex.a.getIntVolatile(c6dVar, c6d.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, nmbVar);
                    c6d.b.incrementAndGet(c6dVar);
                }
            }
            nmbVar = null;
        }
        if (nmbVar != null) {
            if (nmbVar.b) {
                a = this.f.a(nmbVar);
            } else {
                a = this.e.a(nmbVar);
            }
            if (!a) {
                throw new RejectedExecutionException(b00.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (!e() && !d(j)) {
                e();
            }
        } else if (e() || d(atomicLongFieldUpdater.get(this))) {
        } else {
            e();
        }
    }

    public final void c(ay2 ay2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = ay2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            ay2 ay2Var2 = (ay2) c;
                            int b = ay2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = ay2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                cy2 cy2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(cy2Var, j, j2 | i3)) {
                    return;
                }
                this = cy2Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy2.close():void");
    }

    public final boolean d(long j) {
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

    public final boolean e() {
        cy2 cy2Var;
        px5 px5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            ay2 ay2Var = (ay2) this.h.b((int) (2097151 & j));
            if (ay2Var == null) {
                ay2Var = null;
                cy2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = ay2Var.c();
                while (true) {
                    px5Var = w;
                    if (c == px5Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        ay2 ay2Var2 = (ay2) c;
                        i = ay2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = ay2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    cy2 cy2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(cy2Var2, j, j2 | i);
                    cy2Var = cy2Var2;
                    if (compareAndSet) {
                        ay2Var.g(px5Var);
                    }
                    this = cy2Var;
                } else {
                    continue;
                }
            }
            if (ay2Var == null) {
                return false;
            }
            if (ay2.r.compareAndSet(ay2Var, -1, 0)) {
                LockSupport.unpark(ay2Var);
                return true;
            }
            this = cy2Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ag9 ag9Var = this.h;
        int a = ag9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            ay2 ay2Var = (ay2) ag9Var.b(i6);
            if (ay2Var != null) {
                c6d c6dVar = ay2Var.a;
                c6dVar.getClass();
                Object objectVolatile = ex.a.getObjectVolatile(c6dVar, c6d.f);
                int a2 = c6dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = ay2Var.c.ordinal();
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
        sb4.append(u93.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ks2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ks2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        ks2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
