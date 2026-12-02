package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class qz2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(qz2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(qz2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(qz2.class, "_isTerminated$volatile");
    public static final iu5 w = new iu5("NOT_IN_STACK");
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final m35 e;
    public final m35 f;
    public final bj9 h;
    private volatile long parkedWorkersStack$volatile;

    public qz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new xh6();
                        this.f = new xh6();
                        this.h = new bj9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    cqa.h(op8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                cqa.h(jg4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            cqa.h(z00.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        cqa.h(jg4.n(i, "Core pool size ", " should be at least 1"));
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
                oz2 oz2Var = new oz2(this, i3);
                this.h.c(i3, oz2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    oz2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        spb vpbVar;
        long j;
        oz2 oz2Var;
        boolean a;
        pz2 pz2Var;
        wpb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof spb) {
            vpbVar = (spb) runnable;
            vpbVar.a = nanoTime;
            vpbVar.b = z;
        } else {
            vpbVar = new vpb(nanoTime, z, runnable);
        }
        boolean z2 = vpbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof oz2) {
            oz2Var = (oz2) currentThread;
        } else {
            oz2Var = null;
        }
        if (oz2Var == null || oz2Var.n != this) {
            oz2Var = null;
        }
        if (oz2Var != null && (pz2Var = oz2Var.c) != pz2.e && (vpbVar.b || pz2Var != pz2.b)) {
            oz2Var.h = true;
            y9d y9dVar = oz2Var.a;
            y9dVar.getClass();
            vpbVar = (spb) qx.a(y9d.f, y9dVar, vpbVar);
            if (vpbVar != null) {
                AtomicReferenceArray atomicReferenceArray = y9dVar.a;
                if (y9dVar.a() != 127) {
                    if (vpbVar.b) {
                        y9d.c.incrementAndGet(y9dVar);
                    }
                    int intVolatile = qx.a.getIntVolatile(y9dVar, y9d.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, vpbVar);
                    y9d.b.incrementAndGet(y9dVar);
                }
            }
            vpbVar = null;
        }
        if (vpbVar != null) {
            if (vpbVar.b) {
                a = this.f.a(vpbVar);
            } else {
                a = this.e.a(vpbVar);
            }
            if (!a) {
                throw new RejectedExecutionException(z00.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(oz2 oz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = oz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            oz2 oz2Var2 = (oz2) c;
                            int b = oz2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = oz2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                qz2 qz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(qz2Var, j, j2 | i3)) {
                    return;
                }
                this = qz2Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz2.close():void");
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
        qz2 qz2Var;
        iu5 iu5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            oz2 oz2Var = (oz2) this.h.b((int) (2097151 & j));
            if (oz2Var == null) {
                oz2Var = null;
                qz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = oz2Var.c();
                while (true) {
                    iu5Var = w;
                    if (c == iu5Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        oz2 oz2Var2 = (oz2) c;
                        i = oz2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = oz2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    qz2 qz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(qz2Var2, j, j2 | i);
                    qz2Var = qz2Var2;
                    if (compareAndSet) {
                        oz2Var.g(iu5Var);
                    }
                    this = qz2Var;
                } else {
                    continue;
                }
            }
            if (oz2Var == null) {
                return false;
            }
            if (oz2.r.compareAndSet(oz2Var, -1, 0)) {
                LockSupport.unpark(oz2Var);
                return true;
            }
            this = qz2Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        bj9 bj9Var = this.h;
        int a = bj9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            oz2 oz2Var = (oz2) bj9Var.b(i6);
            if (oz2Var != null) {
                y9d y9dVar = oz2Var.a;
                y9dVar.getClass();
                Object objectVolatile = qx.a.getObjectVolatile(y9dVar, y9d.f);
                int a2 = y9dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = oz2Var.c.ordinal();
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
        sb4.append(kb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        wt2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        wt2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        wt2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
