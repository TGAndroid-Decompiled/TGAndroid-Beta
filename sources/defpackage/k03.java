package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class k03 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(k03.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(k03.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(k03.class, "_isTerminated$volatile");
    public static final zk9 w = new zk9("NOT_IN_STACK", (byte) 1);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final y55 e;
    public final y55 f;
    public final lm9 h;
    private volatile long parkedWorkersStack$volatile;

    public k03(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new qk6();
                        this.f = new qk6();
                        this.h = new lm9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    kja.j(dt8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                kja.j(jo4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            kja.j(o40.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        kja.j(jo4.n(i, "Core pool size ", " should be at least 1"));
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
                i03 i03Var = new i03(this, i3);
                this.h.c(i3, i03Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    i03Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        ztb cubVar;
        long j;
        i03 i03Var;
        boolean a;
        j03 j03Var;
        dub.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof ztb) {
            cubVar = (ztb) runnable;
            cubVar.a = nanoTime;
            cubVar.b = z;
        } else {
            cubVar = new cub(nanoTime, z, runnable);
        }
        boolean z2 = cubVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof i03) {
            i03Var = (i03) currentThread;
        } else {
            i03Var = null;
        }
        if (i03Var == null || i03Var.n != this) {
            i03Var = null;
        }
        if (i03Var != null && (j03Var = i03Var.c) != j03.e && (cubVar.b || j03Var != j03.b)) {
            i03Var.h = true;
            hed hedVar = i03Var.a;
            hedVar.getClass();
            cubVar = (ztb) cy.a(hed.f, hedVar, cubVar);
            if (cubVar != null) {
                AtomicReferenceArray atomicReferenceArray = hedVar.a;
                if (hedVar.a() != 127) {
                    if (cubVar.b) {
                        hed.c.incrementAndGet(hedVar);
                    }
                    int intVolatile = cy.a.getIntVolatile(hedVar, hed.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, cubVar);
                    hed.b.incrementAndGet(hedVar);
                }
            }
            cubVar = null;
        }
        if (cubVar != null) {
            if (cubVar.b) {
                a = this.f.a(cubVar);
            } else {
                a = this.e.a(cubVar);
            }
            if (!a) {
                throw new RejectedExecutionException(o40.l(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(i03 i03Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = i03Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            i03 i03Var2 = (i03) c;
                            int b = i03Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = i03Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                k03 k03Var = this;
                if (atomicLongFieldUpdater.compareAndSet(k03Var, j, j2 | i3)) {
                    return;
                }
                this = k03Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k03.close():void");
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
        k03 k03Var;
        zk9 zk9Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            i03 i03Var = (i03) this.h.b((int) (2097151 & j));
            if (i03Var == null) {
                i03Var = null;
                k03Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = i03Var.c();
                while (true) {
                    zk9Var = w;
                    if (c == zk9Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        i03 i03Var2 = (i03) c;
                        i = i03Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = i03Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    k03 k03Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(k03Var2, j, j2 | i);
                    k03Var = k03Var2;
                    if (compareAndSet) {
                        i03Var.g(zk9Var);
                    }
                    this = k03Var;
                } else {
                    continue;
                }
            }
            if (i03Var == null) {
                return false;
            }
            if (i03.r.compareAndSet(i03Var, -1, 0)) {
                LockSupport.unpark(i03Var);
                return true;
            }
            this = k03Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        lm9 lm9Var = this.h;
        int a = lm9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            i03 i03Var = (i03) lm9Var.b(i6);
            if (i03Var != null) {
                hed hedVar = i03Var.a;
                hedVar.getClass();
                Object objectVolatile = cy.a.getObjectVolatile(hedVar, hed.f);
                int a2 = hedVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = i03Var.c.ordinal();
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
        sb4.append(gc3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        zu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        zu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        zu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
