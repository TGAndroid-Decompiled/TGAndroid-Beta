package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class cy2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(cy2.class, "workerCtl$volatile");
    public static final long s = ex.a.objectFieldOffset(cy2.class.getDeclaredField("workerCtl$volatile"));
    public final v7d a;
    public final ec9 b;
    public dy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final ey2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public cy2(ey2 ey2Var, int i) {
        this.n = ey2Var;
        setDaemon(true);
        setContextClassLoader(ey2.class.getClassLoader());
        this.a = new v7d();
        this.b = new Object();
        this.c = dy2.d;
        this.nextParkedWorker = ey2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final snb a(boolean z) {
        snb e;
        snb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        dy2 dy2Var = this.c;
        ey2 ey2Var = this.n;
        snb snbVar = null;
        boolean z2 = true;
        v7d v7dVar = this.a;
        dy2 dy2Var2 = dy2.a;
        if (dy2Var != dy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ey2.r;
            do {
                j = atomicLongFieldUpdater.get(ey2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    v7dVar.getClass();
                    long j2 = v7d.f;
                    loop1: while (true) {
                        unsafe = ex.a;
                        snb snbVar2 = (snb) unsafe.getObjectVolatile(v7dVar, j2);
                        if (snbVar2 == null || !snbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(v7dVar, v7d.f, snbVar2, (Object) null)) {
                                snbVar = snbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(v7dVar, j2) == snbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(v7dVar, v7d.e);
                    int intVolatile2 = unsafe.getIntVolatile(v7dVar, v7d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ex.a.getIntVolatile(v7dVar, v7d.d) != 0) {
                            intVolatile2--;
                            snb c = v7dVar.c(intVolatile2, true);
                            if (c != null) {
                                snbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (snbVar == null) {
                        snb snbVar3 = (snb) ey2Var.f.d();
                        if (snbVar3 == null) {
                            return i(1);
                        }
                        return snbVar3;
                    }
                    return snbVar;
                }
            } while (!ey2.r.compareAndSet(ey2Var, j, j - 4398046511104L));
            this.c = dy2Var2;
        }
        if (z) {
            if (d(ey2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            v7dVar.getClass();
            snb snbVar4 = (snb) ex.a(v7d.f, v7dVar, null);
            if (snbVar4 == null) {
                snbVar4 = v7dVar.b();
            }
            if (snbVar4 != null) {
                return snbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            snb e3 = e();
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

    public final snb e() {
        int d = d(2);
        ey2 ey2Var = this.n;
        u15 u15Var = ey2Var.f;
        u15 u15Var2 = ey2Var.e;
        if (d == 0) {
            snb snbVar = (snb) u15Var2.d();
            if (snbVar != null) {
                return snbVar;
            }
            return (snb) u15Var.d();
        }
        snb snbVar2 = (snb) u15Var.d();
        if (snbVar2 != null) {
            return snbVar2;
        }
        return (snb) u15Var2.d();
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

    public final boolean h(dy2 dy2Var) {
        boolean z;
        dy2 dy2Var2 = this.c;
        if (dy2Var2 == dy2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ey2.r.addAndGet(this.n, 4398046511104L);
        }
        if (dy2Var2 != dy2Var) {
            this.c = dy2Var;
        }
        return z;
    }

    public final snb i(int i) {
        int i2;
        long j;
        boolean z;
        snb snbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ey2.r;
        ey2 ey2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(ey2Var) & 2097151);
        snb snbVar2 = null;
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
            cy2 cy2Var = (cy2) ey2Var.h.b(d);
            if (cy2Var != null && cy2Var != this) {
                v7d v7dVar = cy2Var.a;
                if (i4 == 3) {
                    snbVar = v7dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    v7dVar.getClass();
                    Unsafe unsafe2 = ex.a;
                    int intVolatile = unsafe2.getIntVolatile(v7dVar, v7d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(v7dVar, v7d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ex.a.getIntVolatile(v7dVar, v7d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            snb c = v7dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                snbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    snbVar = snbVar2;
                }
                ec9 ec9Var = this.b;
                if (snbVar != null) {
                    ec9Var.a = snbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = v7d.f;
                    while (true) {
                        snb snbVar3 = (snb) ex.a.getObjectVolatile(v7dVar, j5);
                        if (snbVar3 == null) {
                            break;
                        }
                        if (snbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        wnb.f.getClass();
                        v7d v7dVar2 = v7dVar;
                        long nanoTime = System.nanoTime() - snbVar3.a;
                        long j6 = wnb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ex.a;
                            if (unsafe.compareAndSwapObject(v7dVar2, v7d.f, snbVar3, (Object) null)) {
                                ec9Var.a = snbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(v7dVar2, j5) == snbVar3);
                        v7dVar = v7dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    snb snbVar4 = (snb) ec9Var.a;
                    ec9Var.a = null;
                    return snbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            snbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy2.run():void");
    }
}
