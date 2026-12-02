package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class oz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final long s = qx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final y9d a;
    public final zd9 b;
    public pz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final qz2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public oz2(qz2 qz2Var, int i) {
        this.n = qz2Var;
        setDaemon(true);
        setContextClassLoader(qz2.class.getClassLoader());
        this.a = new y9d();
        this.b = new Object();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final spb a(boolean z) {
        spb e;
        spb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        spb spbVar = null;
        boolean z2 = true;
        y9d y9dVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    y9dVar.getClass();
                    long j2 = y9d.f;
                    loop1: while (true) {
                        unsafe = qx.a;
                        spb spbVar2 = (spb) unsafe.getObjectVolatile(y9dVar, j2);
                        if (spbVar2 == null || !spbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = qx.a;
                            if (unsafe2.compareAndSwapObject(y9dVar, y9d.f, spbVar2, (Object) null)) {
                                spbVar = spbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(y9dVar, j2) == spbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(y9dVar, y9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(y9dVar, y9d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && qx.a.getIntVolatile(y9dVar, y9d.d) != 0) {
                            intVolatile2--;
                            spb c = y9dVar.c(intVolatile2, true);
                            if (c != null) {
                                spbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (spbVar == null) {
                        spb spbVar3 = (spb) qz2Var.f.d();
                        if (spbVar3 == null) {
                            return i(1);
                        }
                        return spbVar3;
                    }
                    return spbVar;
                }
            } while (!qz2.r.compareAndSet(qz2Var, j, j - 4398046511104L));
            this.c = pz2Var2;
        }
        if (z) {
            if (d(qz2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            y9dVar.getClass();
            spb spbVar4 = (spb) qx.a(y9d.f, y9dVar, null);
            if (spbVar4 == null) {
                spbVar4 = y9dVar.b();
            }
            if (spbVar4 != null) {
                return spbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            spb e3 = e();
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

    public final spb e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        m35 m35Var = qz2Var.f;
        m35 m35Var2 = qz2Var.e;
        if (d == 0) {
            spb spbVar = (spb) m35Var2.d();
            if (spbVar != null) {
                return spbVar;
            }
            return (spb) m35Var.d();
        }
        spb spbVar2 = (spb) m35Var.d();
        if (spbVar2 != null) {
            return spbVar2;
        }
        return (spb) m35Var2.d();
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

    public final boolean h(pz2 pz2Var) {
        boolean z;
        pz2 pz2Var2 = this.c;
        if (pz2Var2 == pz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            qz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (pz2Var2 != pz2Var) {
            this.c = pz2Var;
        }
        return z;
    }

    public final spb i(int i) {
        int i2;
        long j;
        boolean z;
        spb spbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        spb spbVar2 = null;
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
            oz2 oz2Var = (oz2) qz2Var.h.b(d);
            if (oz2Var != null && oz2Var != this) {
                y9d y9dVar = oz2Var.a;
                if (i4 == 3) {
                    spbVar = y9dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    y9dVar.getClass();
                    Unsafe unsafe2 = qx.a;
                    int intVolatile = unsafe2.getIntVolatile(y9dVar, y9d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(y9dVar, y9d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (qx.a.getIntVolatile(y9dVar, y9d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            spb c = y9dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                spbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    spbVar = spbVar2;
                }
                zd9 zd9Var = this.b;
                if (spbVar != null) {
                    zd9Var.a = spbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = y9d.f;
                    while (true) {
                        spb spbVar3 = (spb) qx.a.getObjectVolatile(y9dVar, j5);
                        if (spbVar3 == null) {
                            break;
                        }
                        if (spbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        wpb.f.getClass();
                        y9d y9dVar2 = y9dVar;
                        long nanoTime = System.nanoTime() - spbVar3.a;
                        long j6 = wpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = qx.a;
                            if (unsafe.compareAndSwapObject(y9dVar2, y9d.f, spbVar3, (Object) null)) {
                                zd9Var.a = spbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(y9dVar2, j5) == spbVar3);
                        y9dVar = y9dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    spb spbVar4 = (spb) zd9Var.a;
                    zd9Var.a = null;
                    return spbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            spbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz2.run():void");
    }
}
