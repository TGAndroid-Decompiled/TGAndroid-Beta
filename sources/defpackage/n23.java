package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class n23 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(n23.class, "workerCtl$volatile");
    public static final long s = ez.a.objectFieldOffset(n23.class.getDeclaredField("workerCtl$volatile"));
    public final aqd a;
    public final fp9 b;
    public o23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final p23 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public n23(p23 p23Var, int i) {
        this.n = p23Var;
        setDaemon(true);
        setContextClassLoader(p23.class.getClassLoader());
        this.a = new aqd();
        this.b = new Object();
        this.c = o23.d;
        this.nextParkedWorker = p23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final y2c a(boolean z) {
        y2c e;
        y2c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        o23 o23Var = this.c;
        p23 p23Var = this.n;
        y2c y2cVar = null;
        boolean z2 = true;
        aqd aqdVar = this.a;
        o23 o23Var2 = o23.a;
        if (o23Var != o23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = p23.r;
            do {
                j = atomicLongFieldUpdater.get(p23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    aqdVar.getClass();
                    long j2 = aqd.f;
                    loop1: while (true) {
                        unsafe = ez.a;
                        y2c y2cVar2 = (y2c) unsafe.getObjectVolatile(aqdVar, j2);
                        if (y2cVar2 == null || !y2cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(aqdVar, aqd.f, y2cVar2, (Object) null)) {
                                y2cVar = y2cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(aqdVar, j2) == y2cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(aqdVar, aqd.e);
                    int intVolatile2 = unsafe.getIntVolatile(aqdVar, aqd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ez.a.getIntVolatile(aqdVar, aqd.d) != 0) {
                            intVolatile2--;
                            y2c c = aqdVar.c(intVolatile2, true);
                            if (c != null) {
                                y2cVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (y2cVar == null) {
                        y2c y2cVar3 = (y2c) p23Var.f.d();
                        if (y2cVar3 == null) {
                            return i(1);
                        }
                        return y2cVar3;
                    }
                    return y2cVar;
                }
            } while (!p23.r.compareAndSet(p23Var, j, j - 4398046511104L));
            this.c = o23Var2;
        }
        if (z) {
            if (d(p23Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            aqdVar.getClass();
            y2c y2cVar4 = (y2c) ez.a(aqd.f, aqdVar, null);
            if (y2cVar4 == null) {
                y2cVar4 = aqdVar.b();
            }
            if (y2cVar4 != null) {
                return y2cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            y2c e3 = e();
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

    public final y2c e() {
        int d = d(2);
        p23 p23Var = this.n;
        ub5 ub5Var = p23Var.f;
        ub5 ub5Var2 = p23Var.e;
        if (d == 0) {
            y2c y2cVar = (y2c) ub5Var2.d();
            if (y2cVar != null) {
                return y2cVar;
            }
            return (y2c) ub5Var.d();
        }
        y2c y2cVar2 = (y2c) ub5Var.d();
        if (y2cVar2 != null) {
            return y2cVar2;
        }
        return (y2c) ub5Var2.d();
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

    public final boolean h(o23 o23Var) {
        boolean z;
        o23 o23Var2 = this.c;
        if (o23Var2 == o23.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            p23.r.addAndGet(this.n, 4398046511104L);
        }
        if (o23Var2 != o23Var) {
            this.c = o23Var;
        }
        return z;
    }

    public final y2c i(int i) {
        int i2;
        long j;
        boolean z;
        y2c y2cVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p23.r;
        p23 p23Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(p23Var) & 2097151);
        y2c y2cVar2 = null;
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
            n23 n23Var = (n23) p23Var.h.b(d);
            if (n23Var != null && n23Var != this) {
                aqd aqdVar = n23Var.a;
                if (i4 == 3) {
                    y2cVar = aqdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    aqdVar.getClass();
                    Unsafe unsafe2 = ez.a;
                    int intVolatile = unsafe2.getIntVolatile(aqdVar, aqd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(aqdVar, aqd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ez.a.getIntVolatile(aqdVar, aqd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            y2c c = aqdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                y2cVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    y2cVar = y2cVar2;
                }
                fp9 fp9Var = this.b;
                if (y2cVar != null) {
                    fp9Var.a = y2cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = aqd.f;
                    while (true) {
                        y2c y2cVar3 = (y2c) ez.a.getObjectVolatile(aqdVar, j5);
                        if (y2cVar3 == null) {
                            break;
                        }
                        if (y2cVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        c3c.f.getClass();
                        aqd aqdVar2 = aqdVar;
                        long nanoTime = System.nanoTime() - y2cVar3.a;
                        long j6 = c3c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ez.a;
                            if (unsafe.compareAndSwapObject(aqdVar2, aqd.f, y2cVar3, (Object) null)) {
                                fp9Var.a = y2cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(aqdVar2, j5) == y2cVar3);
                        aqdVar = aqdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    y2c y2cVar4 = (y2c) fp9Var.a;
                    fp9Var.a = null;
                    return y2cVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            y2cVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n23.run():void");
    }
}
