package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class pz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(pz2.class, "workerCtl$volatile");
    public static final long s = rx.a.objectFieldOffset(pz2.class.getDeclaredField("workerCtl$volatile"));
    public final x9d a;
    public final zd9 b;
    public qz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final rz2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public pz2(rz2 rz2Var, int i) {
        this.n = rz2Var;
        setDaemon(true);
        setContextClassLoader(rz2.class.getClassLoader());
        this.a = new x9d();
        this.b = new Object();
        this.c = qz2.d;
        this.nextParkedWorker = rz2.w;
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
        qz2 qz2Var = this.c;
        rz2 rz2Var = this.n;
        spb spbVar = null;
        boolean z2 = true;
        x9d x9dVar = this.a;
        qz2 qz2Var2 = qz2.a;
        if (qz2Var != qz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = rz2.r;
            do {
                j = atomicLongFieldUpdater.get(rz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    x9dVar.getClass();
                    long j2 = x9d.f;
                    loop1: while (true) {
                        unsafe = rx.a;
                        spb spbVar2 = (spb) unsafe.getObjectVolatile(x9dVar, j2);
                        if (spbVar2 == null || !spbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(x9dVar, x9d.f, spbVar2, (Object) null)) {
                                spbVar = spbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(x9dVar, j2) == spbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(x9dVar, x9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(x9dVar, x9d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && rx.a.getIntVolatile(x9dVar, x9d.d) != 0) {
                            intVolatile2--;
                            spb c = x9dVar.c(intVolatile2, true);
                            if (c != null) {
                                spbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (spbVar == null) {
                        spb spbVar3 = (spb) rz2Var.f.d();
                        if (spbVar3 == null) {
                            return i(1);
                        }
                        return spbVar3;
                    }
                    return spbVar;
                }
            } while (!rz2.r.compareAndSet(rz2Var, j, j - 4398046511104L));
            this.c = qz2Var2;
        }
        if (z) {
            if (d(rz2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            x9dVar.getClass();
            spb spbVar4 = (spb) rx.a(x9d.f, x9dVar, null);
            if (spbVar4 == null) {
                spbVar4 = x9dVar.b();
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
        rz2 rz2Var = this.n;
        n35 n35Var = rz2Var.f;
        n35 n35Var2 = rz2Var.e;
        if (d == 0) {
            spb spbVar = (spb) n35Var2.d();
            if (spbVar != null) {
                return spbVar;
            }
            return (spb) n35Var.d();
        }
        spb spbVar2 = (spb) n35Var.d();
        if (spbVar2 != null) {
            return spbVar2;
        }
        return (spb) n35Var2.d();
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

    public final boolean h(qz2 qz2Var) {
        boolean z;
        qz2 qz2Var2 = this.c;
        if (qz2Var2 == qz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            rz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (qz2Var2 != qz2Var) {
            this.c = qz2Var;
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
        AtomicLongFieldUpdater atomicLongFieldUpdater = rz2.r;
        rz2 rz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(rz2Var) & 2097151);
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
            pz2 pz2Var = (pz2) rz2Var.h.b(d);
            if (pz2Var != null && pz2Var != this) {
                x9d x9dVar = pz2Var.a;
                if (i4 == 3) {
                    spbVar = x9dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    x9dVar.getClass();
                    Unsafe unsafe2 = rx.a;
                    int intVolatile = unsafe2.getIntVolatile(x9dVar, x9d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(x9dVar, x9d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (rx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            spb c = x9dVar.c(intVolatile, z);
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
                    long j5 = x9d.f;
                    while (true) {
                        spb spbVar3 = (spb) rx.a.getObjectVolatile(x9dVar, j5);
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
                        x9d x9dVar2 = x9dVar;
                        long nanoTime = System.nanoTime() - spbVar3.a;
                        long j6 = wpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = rx.a;
                            if (unsafe.compareAndSwapObject(x9dVar2, x9d.f, spbVar3, (Object) null)) {
                                zd9Var.a = spbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(x9dVar2, j5) == spbVar3);
                        x9dVar = x9dVar2;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz2.run():void");
    }
}
