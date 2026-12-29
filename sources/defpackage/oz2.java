package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class oz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final long s = ny.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final t4g a;
    public final mi9 b;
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
        this.a = new t4g();
        this.b = new Object();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final she a(boolean z) {
        she e;
        she e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        she sheVar = null;
        boolean z2 = true;
        t4g t4gVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    t4gVar.getClass();
                    long j2 = t4g.f;
                    loop1: while (true) {
                        unsafe = ny.a;
                        she sheVar2 = (she) unsafe.getObjectVolatile(t4gVar, j2);
                        if (sheVar2 == null || !sheVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(t4gVar, t4g.f, sheVar2, (Object) null)) {
                                sheVar = sheVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(t4gVar, j2) == sheVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(t4gVar, t4g.e);
                    int intVolatile2 = unsafe.getIntVolatile(t4gVar, t4g.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ny.a.getIntVolatile(t4gVar, t4g.d) != 0) {
                            intVolatile2--;
                            she c = t4gVar.c(intVolatile2, true);
                            if (c != null) {
                                sheVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (sheVar == null) {
                        she sheVar3 = (she) qz2Var.f.d();
                        if (sheVar3 == null) {
                            return i(1);
                        }
                        return sheVar3;
                    }
                    return sheVar;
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
            t4gVar.getClass();
            she sheVar4 = (she) ny.a(t4g.f, t4gVar, null);
            if (sheVar4 == null) {
                sheVar4 = t4gVar.b();
            }
            if (sheVar4 != null) {
                return sheVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            she e3 = e();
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

    public final she e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        p75 p75Var = qz2Var.f;
        p75 p75Var2 = qz2Var.e;
        if (d == 0) {
            she sheVar = (she) p75Var2.d();
            if (sheVar != null) {
                return sheVar;
            }
            return (she) p75Var.d();
        }
        she sheVar2 = (she) p75Var.d();
        if (sheVar2 != null) {
            return sheVar2;
        }
        return (she) p75Var2.d();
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

    public final she i(int i) {
        int i2;
        long j;
        boolean z;
        she sheVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        she sheVar2 = null;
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
                t4g t4gVar = oz2Var.a;
                if (i4 == 3) {
                    sheVar = t4gVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    t4gVar.getClass();
                    Unsafe unsafe2 = ny.a;
                    int intVolatile = unsafe2.getIntVolatile(t4gVar, t4g.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(t4gVar, t4g.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ny.a.getIntVolatile(t4gVar, t4g.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            she c = t4gVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                sheVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    sheVar = sheVar2;
                }
                mi9 mi9Var = this.b;
                if (sheVar != null) {
                    mi9Var.a = sheVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = t4g.f;
                    while (true) {
                        she sheVar3 = (she) ny.a.getObjectVolatile(t4gVar, j5);
                        if (sheVar3 == null) {
                            break;
                        }
                        if (sheVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        xhe.f.getClass();
                        t4g t4gVar2 = t4gVar;
                        long nanoTime = System.nanoTime() - sheVar3.a;
                        long j6 = xhe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ny.a;
                            if (unsafe.compareAndSwapObject(t4gVar2, t4g.f, sheVar3, (Object) null)) {
                                mi9Var.a = sheVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(t4gVar2, j5) == sheVar3);
                        t4gVar = t4gVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    she sheVar4 = (she) mi9Var.a;
                    mi9Var.a = null;
                    return sheVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            sheVar2 = null;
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
