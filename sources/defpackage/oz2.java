package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class oz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final long s = qx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final x9d a;
    public final yd9 b;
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
        this.a = new x9d();
        this.b = new Object();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final rpb a(boolean z) {
        rpb e;
        rpb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        rpb rpbVar = null;
        boolean z2 = true;
        x9d x9dVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    x9dVar.getClass();
                    long j2 = x9d.f;
                    loop1: while (true) {
                        unsafe = qx.a;
                        rpb rpbVar2 = (rpb) unsafe.getObjectVolatile(x9dVar, j2);
                        if (rpbVar2 == null || !rpbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = qx.a;
                            if (unsafe2.compareAndSwapObject(x9dVar, x9d.f, rpbVar2, (Object) null)) {
                                rpbVar = rpbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(x9dVar, j2) == rpbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(x9dVar, x9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(x9dVar, x9d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && qx.a.getIntVolatile(x9dVar, x9d.d) != 0) {
                            intVolatile2--;
                            rpb c = x9dVar.c(intVolatile2, true);
                            if (c != null) {
                                rpbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (rpbVar == null) {
                        rpb rpbVar3 = (rpb) qz2Var.f.d();
                        if (rpbVar3 == null) {
                            return i(1);
                        }
                        return rpbVar3;
                    }
                    return rpbVar;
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
            x9dVar.getClass();
            rpb rpbVar4 = (rpb) qx.a(x9d.f, x9dVar, null);
            if (rpbVar4 == null) {
                rpbVar4 = x9dVar.b();
            }
            if (rpbVar4 != null) {
                return rpbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            rpb e3 = e();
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

    public final rpb e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        l35 l35Var = qz2Var.f;
        l35 l35Var2 = qz2Var.e;
        if (d == 0) {
            rpb rpbVar = (rpb) l35Var2.d();
            if (rpbVar != null) {
                return rpbVar;
            }
            return (rpb) l35Var.d();
        }
        rpb rpbVar2 = (rpb) l35Var.d();
        if (rpbVar2 != null) {
            return rpbVar2;
        }
        return (rpb) l35Var2.d();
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

    public final rpb i(int i) {
        int i2;
        long j;
        boolean z;
        rpb rpbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        rpb rpbVar2 = null;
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
                x9d x9dVar = oz2Var.a;
                if (i4 == 3) {
                    rpbVar = x9dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    x9dVar.getClass();
                    Unsafe unsafe2 = qx.a;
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
                                if (qx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            rpb c = x9dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                rpbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    rpbVar = rpbVar2;
                }
                yd9 yd9Var = this.b;
                if (rpbVar != null) {
                    yd9Var.a = rpbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = x9d.f;
                    while (true) {
                        rpb rpbVar3 = (rpb) qx.a.getObjectVolatile(x9dVar, j5);
                        if (rpbVar3 == null) {
                            break;
                        }
                        if (rpbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        vpb.f.getClass();
                        x9d x9dVar2 = x9dVar;
                        long nanoTime = System.nanoTime() - rpbVar3.a;
                        long j6 = vpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = qx.a;
                            if (unsafe.compareAndSwapObject(x9dVar2, x9d.f, rpbVar3, (Object) null)) {
                                yd9Var.a = rpbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(x9dVar2, j5) == rpbVar3);
                        x9dVar = x9dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    rpb rpbVar4 = (rpb) yd9Var.a;
                    yd9Var.a = null;
                    return rpbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            rpbVar2 = null;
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
