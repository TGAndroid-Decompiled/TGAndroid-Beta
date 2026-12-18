package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class p13 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(p13.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(p13.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(p13.class, "_isTerminated$volatile");
    public static final cv3 w = new cv3("NOT_IN_STACK", (byte) 3);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final na5 e;
    public final na5 f;
    public final lt9 h;
    private volatile long parkedWorkersStack$volatile;

    public p13(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new xp6();
                        this.f = new xp6();
                        this.h = new lt9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    ffa.l(wz8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                ffa.l(nk4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            ffa.l(y40.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        ffa.l(nk4.p(i, "Core pool size ", " should be at least 1"));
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
                n13 n13Var = new n13(this, i3);
                this.h.c(i3, n13Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    n13Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        d2c g2cVar;
        long j;
        n13 n13Var;
        boolean a;
        o13 o13Var;
        h2c.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof d2c) {
            g2cVar = (d2c) runnable;
            g2cVar.a = nanoTime;
            g2cVar.b = z;
        } else {
            g2cVar = new g2c(nanoTime, z, runnable);
        }
        boolean z2 = g2cVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof n13) {
            n13Var = (n13) currentThread;
        } else {
            n13Var = null;
        }
        if (n13Var == null || n13Var.n != this) {
            n13Var = null;
        }
        if (n13Var != null && (o13Var = n13Var.c) != o13.e && (g2cVar.b || o13Var != o13.b)) {
            n13Var.h = true;
            uod uodVar = n13Var.a;
            uodVar.getClass();
            g2cVar = (d2c) ey.a(uod.f, uodVar, g2cVar);
            if (g2cVar != null) {
                AtomicReferenceArray atomicReferenceArray = uodVar.a;
                if (uodVar.a() != 127) {
                    if (g2cVar.b) {
                        uod.c.incrementAndGet(uodVar);
                    }
                    int intVolatile = ey.a.getIntVolatile(uodVar, uod.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, g2cVar);
                    uod.b.incrementAndGet(uodVar);
                }
            }
            g2cVar = null;
        }
        if (g2cVar != null) {
            if (g2cVar.b) {
                a = this.f.a(g2cVar);
            } else {
                a = this.e.a(g2cVar);
            }
            if (!a) {
                throw new RejectedExecutionException(y40.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(n13 n13Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = n13Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            n13 n13Var2 = (n13) c;
                            int b = n13Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = n13Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                p13 p13Var = this;
                if (atomicLongFieldUpdater.compareAndSet(p13Var, j, j2 | i3)) {
                    return;
                }
                this = p13Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p13.close():void");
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
        p13 p13Var;
        cv3 cv3Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            n13 n13Var = (n13) this.h.b((int) (2097151 & j));
            if (n13Var == null) {
                n13Var = null;
                p13Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = n13Var.c();
                while (true) {
                    cv3Var = w;
                    if (c == cv3Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        n13 n13Var2 = (n13) c;
                        i = n13Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = n13Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    p13 p13Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(p13Var2, j, j2 | i);
                    p13Var = p13Var2;
                    if (compareAndSet) {
                        n13Var.g(cv3Var);
                    }
                    this = p13Var;
                } else {
                    continue;
                }
            }
            if (n13Var == null) {
                return false;
            }
            if (n13.r.compareAndSet(n13Var, -1, 0)) {
                LockSupport.unpark(n13Var);
                return true;
            }
            this = p13Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        lt9 lt9Var = this.h;
        int a = lt9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            n13 n13Var = (n13) lt9Var.b(i6);
            if (n13Var != null) {
                uod uodVar = n13Var.a;
                uodVar.getClass();
                Object objectVolatile = ey.a.getObjectVolatile(uodVar, uod.f);
                int a2 = uodVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = n13Var.c.ordinal();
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
        sb4.append(md3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        xv2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        xv2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        xv2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
