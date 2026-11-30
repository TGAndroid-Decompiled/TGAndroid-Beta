package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class ay2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(ay2.class, "workerCtl$volatile");
    public static final long s = ex.a.objectFieldOffset(ay2.class.getDeclaredField("workerCtl$volatile"));
    public final c6d a;
    public final xa9 b;
    public by2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final cy2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public ay2(cy2 cy2Var, int i) {
        this.n = cy2Var;
        setDaemon(true);
        setContextClassLoader(cy2.class.getClassLoader());
        this.a = new c6d();
        this.b = new Object();
        this.c = by2.d;
        this.nextParkedWorker = cy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final kmb a(boolean z) {
        kmb e;
        kmb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        by2 by2Var = this.c;
        cy2 cy2Var = this.n;
        kmb kmbVar = null;
        boolean z2 = true;
        c6d c6dVar = this.a;
        by2 by2Var2 = by2.a;
        if (by2Var != by2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = cy2.r;
            do {
                j = atomicLongFieldUpdater.get(cy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c6dVar.getClass();
                    long j2 = c6d.f;
                    loop1: while (true) {
                        unsafe = ex.a;
                        kmb kmbVar2 = (kmb) unsafe.getObjectVolatile(c6dVar, j2);
                        if (kmbVar2 == null || !kmbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(c6dVar, c6d.f, kmbVar2, (Object) null)) {
                                kmbVar = kmbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(c6dVar, j2) == kmbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(c6dVar, c6d.e);
                    int intVolatile2 = unsafe.getIntVolatile(c6dVar, c6d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ex.a.getIntVolatile(c6dVar, c6d.d) != 0) {
                            intVolatile2--;
                            kmb c = c6dVar.c(intVolatile2, true);
                            if (c != null) {
                                kmbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (kmbVar == null) {
                        kmb kmbVar3 = (kmb) cy2Var.f.d();
                        if (kmbVar3 == null) {
                            return i(1);
                        }
                        return kmbVar3;
                    }
                    return kmbVar;
                }
            } while (!cy2.r.compareAndSet(cy2Var, j, j - 4398046511104L));
            this.c = by2Var2;
        }
        if (z) {
            if (d(cy2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            c6dVar.getClass();
            kmb kmbVar4 = (kmb) ex.a(c6d.f, c6dVar, null);
            if (kmbVar4 == null) {
                kmbVar4 = c6dVar.b();
            }
            if (kmbVar4 != null) {
                return kmbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            kmb e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        if ((i6 & i) == 0) {
            return i5 & i6;
        }
        return (i5 & Integer.MAX_VALUE) % i;
    }

    public final kmb e() {
        int d = d(2);
        cy2 cy2Var = this.n;
        z05 z05Var = cy2Var.f;
        z05 z05Var2 = cy2Var.e;
        if (d == 0) {
            kmb kmbVar = (kmb) z05Var2.d();
            if (kmbVar != null) {
                return kmbVar;
            }
            return (kmb) z05Var.d();
        }
        kmb kmbVar2 = (kmb) z05Var.d();
        if (kmbVar2 != null) {
            return kmbVar2;
        }
        return (kmb) z05Var2.d();
    }

    public final void f(int i) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.n.d);
        sb.append("-worker-");
        if (i == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i);
        }
        sb.append(valueOf);
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(by2 by2Var) {
        boolean z;
        by2 by2Var2 = this.c;
        if (by2Var2 == by2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (by2Var2 != by2Var) {
            this.c = by2Var;
        }
        return z;
    }

    public final kmb i(int i) {
        int i2;
        long j;
        boolean z;
        kmb kmbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = cy2.r;
        cy2 cy2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(cy2Var) & 2097151);
        kmb kmbVar2 = null;
        if (i5 < 2) {
            return null;
        }
        int d = d(i5);
        int i6 = 0;
        long j4 = Long.MAX_VALUE;
        while (i6 < i5) {
            d++;
            if (d > i5) {
                d = 1;
            }
            ay2 ay2Var = (ay2) cy2Var.h.b(d);
            if (ay2Var != null && ay2Var != this) {
                c6d c6dVar = ay2Var.a;
                if (i4 == 3) {
                    kmbVar = c6dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    c6dVar.getClass();
                    Unsafe unsafe2 = ex.a;
                    int intVolatile = unsafe2.getIntVolatile(c6dVar, c6d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(c6dVar, c6d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ex.a.getIntVolatile(c6dVar, c6d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            kmb c = c6dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                kmbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    kmbVar = kmbVar2;
                }
                xa9 xa9Var = this.b;
                if (kmbVar != null) {
                    xa9Var.a = kmbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = c6d.f;
                    while (true) {
                        kmb kmbVar3 = (kmb) ex.a.getObjectVolatile(c6dVar, j5);
                        if (kmbVar3 == null) {
                            break;
                        }
                        if (kmbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        omb.f.getClass();
                        c6d c6dVar2 = c6dVar;
                        long nanoTime = System.nanoTime() - kmbVar3.a;
                        long j6 = omb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ex.a;
                            if (unsafe.compareAndSwapObject(c6dVar2, c6d.f, kmbVar3, (Object) null)) {
                                xa9Var.a = kmbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(c6dVar2, j5) == kmbVar3);
                        c6dVar = c6dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    kmb kmbVar4 = (kmb) xa9Var.a;
                    xa9Var.a = null;
                    return kmbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            kmbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay2.run():void");
    }
}
