package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class mz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(mz2.class, "workerCtl$volatile");
    public static final long s = ny.a.objectFieldOffset(mz2.class.getDeclaredField("workerCtl$volatile"));
    public final y0g a;
    public final ug9 b;
    public nz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final oz2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public mz2(oz2 oz2Var, int i) {
        this.n = oz2Var;
        setDaemon(true);
        setContextClassLoader(oz2.class.getClassLoader());
        this.a = new y0g();
        this.b = new Object();
        this.c = nz2.d;
        this.nextParkedWorker = oz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final wee a(boolean z) {
        wee e;
        wee e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        nz2 nz2Var = this.c;
        oz2 oz2Var = this.n;
        wee weeVar = null;
        boolean z2 = true;
        y0g y0gVar = this.a;
        nz2 nz2Var2 = nz2.a;
        if (nz2Var != nz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = oz2.r;
            do {
                j = atomicLongFieldUpdater.get(oz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    y0gVar.getClass();
                    long j2 = y0g.f;
                    loop1: while (true) {
                        unsafe = ny.a;
                        wee weeVar2 = (wee) unsafe.getObjectVolatile(y0gVar, j2);
                        if (weeVar2 == null || !weeVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(y0gVar, y0g.f, weeVar2, (Object) null)) {
                                weeVar = weeVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(y0gVar, j2) == weeVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(y0gVar, y0g.e);
                    int intVolatile2 = unsafe.getIntVolatile(y0gVar, y0g.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ny.a.getIntVolatile(y0gVar, y0g.d) != 0) {
                            intVolatile2--;
                            wee c = y0gVar.c(intVolatile2, true);
                            if (c != null) {
                                weeVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (weeVar == null) {
                        wee weeVar3 = (wee) oz2Var.f.d();
                        if (weeVar3 == null) {
                            return i(1);
                        }
                        return weeVar3;
                    }
                    return weeVar;
                }
            } while (!oz2.r.compareAndSet(oz2Var, j, j - 4398046511104L));
            this.c = nz2Var2;
        }
        if (z) {
            if (d(oz2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            y0gVar.getClass();
            wee weeVar4 = (wee) ny.a(y0g.f, y0gVar, null);
            if (weeVar4 == null) {
                weeVar4 = y0gVar.b();
            }
            if (weeVar4 != null) {
                return weeVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            wee e3 = e();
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

    public final wee e() {
        int d = d(2);
        oz2 oz2Var = this.n;
        o75 o75Var = oz2Var.f;
        o75 o75Var2 = oz2Var.e;
        if (d == 0) {
            wee weeVar = (wee) o75Var2.d();
            if (weeVar != null) {
                return weeVar;
            }
            return (wee) o75Var.d();
        }
        wee weeVar2 = (wee) o75Var.d();
        if (weeVar2 != null) {
            return weeVar2;
        }
        return (wee) o75Var2.d();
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

    public final boolean h(nz2 nz2Var) {
        boolean z;
        nz2 nz2Var2 = this.c;
        if (nz2Var2 == nz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            oz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (nz2Var2 != nz2Var) {
            this.c = nz2Var;
        }
        return z;
    }

    public final wee i(int i) {
        int i2;
        long j;
        boolean z;
        wee weeVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = oz2.r;
        oz2 oz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(oz2Var) & 2097151);
        wee weeVar2 = null;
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
            mz2 mz2Var = (mz2) oz2Var.h.b(d);
            if (mz2Var != null && mz2Var != this) {
                y0g y0gVar = mz2Var.a;
                if (i4 == 3) {
                    weeVar = y0gVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    y0gVar.getClass();
                    Unsafe unsafe2 = ny.a;
                    int intVolatile = unsafe2.getIntVolatile(y0gVar, y0g.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(y0gVar, y0g.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ny.a.getIntVolatile(y0gVar, y0g.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            wee c = y0gVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                weeVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    weeVar = weeVar2;
                }
                ug9 ug9Var = this.b;
                if (weeVar != null) {
                    ug9Var.a = weeVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = y0g.f;
                    while (true) {
                        wee weeVar3 = (wee) ny.a.getObjectVolatile(y0gVar, j5);
                        if (weeVar3 == null) {
                            break;
                        }
                        if (weeVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        bfe.f.getClass();
                        y0g y0gVar2 = y0gVar;
                        long nanoTime = System.nanoTime() - weeVar3.a;
                        long j6 = bfe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ny.a;
                            if (unsafe.compareAndSwapObject(y0gVar2, y0g.f, weeVar3, (Object) null)) {
                                ug9Var.a = weeVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(y0gVar2, j5) == weeVar3);
                        y0gVar = y0gVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    wee weeVar4 = (wee) ug9Var.a;
                    ug9Var.a = null;
                    return weeVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            weeVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz2.run():void");
    }
}
