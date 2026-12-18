package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class n13 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(n13.class, "workerCtl$volatile");
    public static final long s = ey.a.objectFieldOffset(n13.class.getDeclaredField("workerCtl$volatile"));
    public final uod a;
    public final mo9 b;
    public o13 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final p13 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public n13(p13 p13Var, int i) {
        this.n = p13Var;
        setDaemon(true);
        setContextClassLoader(p13.class.getClassLoader());
        this.a = new uod();
        this.b = new Object();
        this.c = o13.d;
        this.nextParkedWorker = p13.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final d2c a(boolean z) {
        d2c e;
        d2c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        o13 o13Var = this.c;
        p13 p13Var = this.n;
        d2c d2cVar = null;
        boolean z2 = true;
        uod uodVar = this.a;
        o13 o13Var2 = o13.a;
        if (o13Var != o13Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = p13.r;
            do {
                j = atomicLongFieldUpdater.get(p13Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    uodVar.getClass();
                    long j2 = uod.f;
                    loop1: while (true) {
                        unsafe = ey.a;
                        d2c d2cVar2 = (d2c) unsafe.getObjectVolatile(uodVar, j2);
                        if (d2cVar2 == null || !d2cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ey.a;
                            if (unsafe2.compareAndSwapObject(uodVar, uod.f, d2cVar2, (Object) null)) {
                                d2cVar = d2cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(uodVar, j2) == d2cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(uodVar, uod.e);
                    int intVolatile2 = unsafe.getIntVolatile(uodVar, uod.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ey.a.getIntVolatile(uodVar, uod.d) != 0) {
                            intVolatile2--;
                            d2c c = uodVar.c(intVolatile2, true);
                            if (c != null) {
                                d2cVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (d2cVar == null) {
                        d2c d2cVar3 = (d2c) p13Var.f.d();
                        if (d2cVar3 == null) {
                            return i(1);
                        }
                        return d2cVar3;
                    }
                    return d2cVar;
                }
            } while (!p13.r.compareAndSet(p13Var, j, j - 4398046511104L));
            this.c = o13Var2;
        }
        if (z) {
            if (d(p13Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            uodVar.getClass();
            d2c d2cVar4 = (d2c) ey.a(uod.f, uodVar, null);
            if (d2cVar4 == null) {
                d2cVar4 = uodVar.b();
            }
            if (d2cVar4 != null) {
                return d2cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            d2c e3 = e();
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

    public final d2c e() {
        int d = d(2);
        p13 p13Var = this.n;
        na5 na5Var = p13Var.f;
        na5 na5Var2 = p13Var.e;
        if (d == 0) {
            d2c d2cVar = (d2c) na5Var2.d();
            if (d2cVar != null) {
                return d2cVar;
            }
            return (d2c) na5Var.d();
        }
        d2c d2cVar2 = (d2c) na5Var.d();
        if (d2cVar2 != null) {
            return d2cVar2;
        }
        return (d2c) na5Var2.d();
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

    public final boolean h(o13 o13Var) {
        boolean z;
        o13 o13Var2 = this.c;
        if (o13Var2 == o13.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            p13.r.addAndGet(this.n, 4398046511104L);
        }
        if (o13Var2 != o13Var) {
            this.c = o13Var;
        }
        return z;
    }

    public final d2c i(int i) {
        int i2;
        long j;
        boolean z;
        d2c d2cVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p13.r;
        p13 p13Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(p13Var) & 2097151);
        d2c d2cVar2 = null;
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
            n13 n13Var = (n13) p13Var.h.b(d);
            if (n13Var != null && n13Var != this) {
                uod uodVar = n13Var.a;
                if (i4 == 3) {
                    d2cVar = uodVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    uodVar.getClass();
                    Unsafe unsafe2 = ey.a;
                    int intVolatile = unsafe2.getIntVolatile(uodVar, uod.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(uodVar, uod.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ey.a.getIntVolatile(uodVar, uod.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            d2c c = uodVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                d2cVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    d2cVar = d2cVar2;
                }
                mo9 mo9Var = this.b;
                if (d2cVar != null) {
                    mo9Var.a = d2cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = uod.f;
                    while (true) {
                        d2c d2cVar3 = (d2c) ey.a.getObjectVolatile(uodVar, j5);
                        if (d2cVar3 == null) {
                            break;
                        }
                        if (d2cVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        h2c.f.getClass();
                        uod uodVar2 = uodVar;
                        long nanoTime = System.nanoTime() - d2cVar3.a;
                        long j6 = h2c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ey.a;
                            if (unsafe.compareAndSwapObject(uodVar2, uod.f, d2cVar3, (Object) null)) {
                                mo9Var.a = d2cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(uodVar2, j5) == d2cVar3);
                        uodVar = uodVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    d2c d2cVar4 = (d2c) mo9Var.a;
                    mo9Var.a = null;
                    return d2cVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            d2cVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n13.run():void");
    }
}
