package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class r23 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(r23.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(r23.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(r23.class, "_isTerminated$volatile");
    public static final e36 w = new e36("NOT_IN_STACK", (byte) 2);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final xb5 e;
    public final xb5 f;
    public final cv9 h;
    private volatile long parkedWorkersStack$volatile;

    public r23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new gr6();
                        this.f = new gr6();
                        this.h = new cv9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    vga.n(j19.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                vga.n(rl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            vga.n(y50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        vga.n(rl4.p(i, "Core pool size ", " should be at least 1"));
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
                p23 p23Var = new p23(this, i3);
                this.h.c(i3, p23Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    p23Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        e4c h4cVar;
        long j;
        p23 p23Var;
        boolean a;
        q23 q23Var;
        i4c.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof e4c) {
            h4cVar = (e4c) runnable;
            h4cVar.a = nanoTime;
            h4cVar.b = z;
        } else {
            h4cVar = new h4c(nanoTime, z, runnable);
        }
        boolean z2 = h4cVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof p23) {
            p23Var = (p23) currentThread;
        } else {
            p23Var = null;
        }
        if (p23Var == null || p23Var.n != this) {
            p23Var = null;
        }
        if (p23Var != null && (q23Var = p23Var.c) != q23.e && (h4cVar.b || q23Var != q23.b)) {
            p23Var.h = true;
            jrd jrdVar = p23Var.a;
            jrdVar.getClass();
            h4cVar = (e4c) ez.a(jrd.f, jrdVar, h4cVar);
            if (h4cVar != null) {
                AtomicReferenceArray atomicReferenceArray = jrdVar.a;
                if (jrdVar.a() != 127) {
                    if (h4cVar.b) {
                        jrd.c.incrementAndGet(jrdVar);
                    }
                    int intVolatile = ez.a.getIntVolatile(jrdVar, jrd.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, h4cVar);
                    jrd.b.incrementAndGet(jrdVar);
                }
            }
            h4cVar = null;
        }
        if (h4cVar != null) {
            if (h4cVar.b) {
                a = this.f.a(h4cVar);
            } else {
                a = this.e.a(h4cVar);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r23.close():void");
    }

    public final void d(p23 p23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = p23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            p23 p23Var2 = (p23) c;
                            int b = p23Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = p23Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                r23 r23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(r23Var, j, j2 | i3)) {
                    return;
                }
                this = r23Var;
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
        r23 r23Var;
        e36 e36Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            p23 p23Var = (p23) this.h.b((int) (2097151 & j));
            if (p23Var == null) {
                p23Var = null;
                r23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = p23Var.c();
                while (true) {
                    e36Var = w;
                    if (c == e36Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        p23 p23Var2 = (p23) c;
                        i = p23Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = p23Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    r23 r23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(r23Var2, j, j2 | i);
                    r23Var = r23Var2;
                    if (compareAndSet) {
                        p23Var.g(e36Var);
                    }
                    this = r23Var;
                } else {
                    continue;
                }
            }
            if (p23Var == null) {
                return false;
            }
            if (p23.r.compareAndSet(p23Var, -1, 0)) {
                LockSupport.unpark(p23Var);
                return true;
            }
            this = r23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        cv9 cv9Var = this.h;
        int a = cv9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            p23 p23Var = (p23) cv9Var.b(i6);
            if (p23Var != null) {
                jrd jrdVar = p23Var.a;
                jrdVar.getClass();
                Object objectVolatile = ez.a.getObjectVolatile(jrdVar, jrd.f);
                int a2 = jrdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = p23Var.c.ordinal();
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
        sb4.append(qe3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ax2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ax2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        ax2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
