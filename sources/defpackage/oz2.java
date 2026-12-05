package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class oz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final long s = rx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final mbd a;
    public final ef9 b;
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
        this.a = new mbd();
        this.b = new Object();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final frb a(boolean z) {
        frb e;
        frb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        frb frbVar = null;
        boolean z2 = true;
        mbd mbdVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mbdVar.getClass();
                    long j2 = mbd.f;
                    loop1: while (true) {
                        unsafe = rx.a;
                        frb frbVar2 = (frb) unsafe.getObjectVolatile(mbdVar, j2);
                        if (frbVar2 == null || !frbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(mbdVar, mbd.f, frbVar2, (Object) null)) {
                                frbVar = frbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(mbdVar, j2) == frbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(mbdVar, mbd.e);
                    int intVolatile2 = unsafe.getIntVolatile(mbdVar, mbd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && rx.a.getIntVolatile(mbdVar, mbd.d) != 0) {
                            intVolatile2--;
                            frb c = mbdVar.c(intVolatile2, true);
                            if (c != null) {
                                frbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (frbVar == null) {
                        frb frbVar3 = (frb) qz2Var.f.d();
                        if (frbVar3 == null) {
                            return i(1);
                        }
                        return frbVar3;
                    }
                    return frbVar;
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
            mbdVar.getClass();
            frb frbVar4 = (frb) rx.a(mbd.f, mbdVar, null);
            if (frbVar4 == null) {
                frbVar4 = mbdVar.b();
            }
            if (frbVar4 != null) {
                return frbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            frb e3 = e();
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

    public final frb e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        v35 v35Var = qz2Var.f;
        v35 v35Var2 = qz2Var.e;
        if (d == 0) {
            frb frbVar = (frb) v35Var2.d();
            if (frbVar != null) {
                return frbVar;
            }
            return (frb) v35Var.d();
        }
        frb frbVar2 = (frb) v35Var.d();
        if (frbVar2 != null) {
            return frbVar2;
        }
        return (frb) v35Var2.d();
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

    public final frb i(int i) {
        int i2;
        long j;
        boolean z;
        frb frbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        frb frbVar2 = null;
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
                mbd mbdVar = oz2Var.a;
                if (i4 == 3) {
                    frbVar = mbdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    mbdVar.getClass();
                    Unsafe unsafe2 = rx.a;
                    int intVolatile = unsafe2.getIntVolatile(mbdVar, mbd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(mbdVar, mbd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (rx.a.getIntVolatile(mbdVar, mbd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            frb c = mbdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                frbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    frbVar = frbVar2;
                }
                ef9 ef9Var = this.b;
                if (frbVar != null) {
                    ef9Var.a = frbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = mbd.f;
                    while (true) {
                        frb frbVar3 = (frb) rx.a.getObjectVolatile(mbdVar, j5);
                        if (frbVar3 == null) {
                            break;
                        }
                        if (frbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        jrb.f.getClass();
                        mbd mbdVar2 = mbdVar;
                        long nanoTime = System.nanoTime() - frbVar3.a;
                        long j6 = jrb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = rx.a;
                            if (unsafe.compareAndSwapObject(mbdVar2, mbd.f, frbVar3, (Object) null)) {
                                ef9Var.a = frbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(mbdVar2, j5) == frbVar3);
                        mbdVar = mbdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    frb frbVar4 = (frb) ef9Var.a;
                    ef9Var.a = null;
                    return frbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            frbVar2 = null;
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
