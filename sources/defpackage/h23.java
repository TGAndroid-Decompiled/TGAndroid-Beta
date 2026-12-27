package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class h23 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(h23.class, "workerCtl$volatile");
    public static final long s = cz.a.objectFieldOffset(h23.class.getDeclaredField("workerCtl$volatile"));
    public final oaf a;
    public final zp9 b;
    public i23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final j23 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public h23(j23 j23Var, int i) {
        this.n = j23Var;
        setDaemon(true);
        setContextClassLoader(j23.class.getClassLoader());
        this.a = new oaf();
        this.b = new Object();
        this.c = i23.d;
        this.nextParkedWorker = j23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final jnd a(boolean z) {
        jnd e;
        jnd e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        i23 i23Var = this.c;
        j23 j23Var = this.n;
        jnd jndVar = null;
        boolean z2 = true;
        oaf oafVar = this.a;
        i23 i23Var2 = i23.a;
        if (i23Var != i23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = j23.r;
            do {
                j = atomicLongFieldUpdater.get(j23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    oafVar.getClass();
                    long j2 = oaf.f;
                    loop1: while (true) {
                        unsafe = cz.a;
                        jnd jndVar2 = (jnd) unsafe.getObjectVolatile(oafVar, j2);
                        if (jndVar2 == null || !jndVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cz.a;
                            if (unsafe2.compareAndSwapObject(oafVar, oaf.f, jndVar2, (Object) null)) {
                                jndVar = jndVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(oafVar, j2) == jndVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(oafVar, oaf.e);
                    int intVolatile2 = unsafe.getIntVolatile(oafVar, oaf.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cz.a.getIntVolatile(oafVar, oaf.d) != 0) {
                            intVolatile2--;
                            jnd c = oafVar.c(intVolatile2, true);
                            if (c != null) {
                                jndVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (jndVar == null) {
                        jnd jndVar3 = (jnd) j23Var.f.d();
                        if (jndVar3 == null) {
                            return i(1);
                        }
                        return jndVar3;
                    }
                    return jndVar;
                }
            } while (!j23.r.compareAndSet(j23Var, j, j - 4398046511104L));
            this.c = i23Var2;
        }
        if (z) {
            if (d(j23Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            oafVar.getClass();
            jnd jndVar4 = (jnd) cz.a(oaf.f, oafVar, null);
            if (jndVar4 == null) {
                jndVar4 = oafVar.b();
            }
            if (jndVar4 != null) {
                return jndVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            jnd e3 = e();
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

    public final jnd e() {
        int d = d(2);
        j23 j23Var = this.n;
        rb5 rb5Var = j23Var.f;
        rb5 rb5Var2 = j23Var.e;
        if (d == 0) {
            jnd jndVar = (jnd) rb5Var2.d();
            if (jndVar != null) {
                return jndVar;
            }
            return (jnd) rb5Var.d();
        }
        jnd jndVar2 = (jnd) rb5Var.d();
        if (jndVar2 != null) {
            return jndVar2;
        }
        return (jnd) rb5Var2.d();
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

    public final boolean h(i23 i23Var) {
        boolean z;
        i23 i23Var2 = this.c;
        if (i23Var2 == i23.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            j23.r.addAndGet(this.n, 4398046511104L);
        }
        if (i23Var2 != i23Var) {
            this.c = i23Var;
        }
        return z;
    }

    public final jnd i(int i) {
        int i2;
        long j;
        boolean z;
        jnd jndVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j23.r;
        j23 j23Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(j23Var) & 2097151);
        jnd jndVar2 = null;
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
            h23 h23Var = (h23) j23Var.h.b(d);
            if (h23Var != null && h23Var != this) {
                oaf oafVar = h23Var.a;
                if (i4 == 3) {
                    jndVar = oafVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    oafVar.getClass();
                    Unsafe unsafe2 = cz.a;
                    int intVolatile = unsafe2.getIntVolatile(oafVar, oaf.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(oafVar, oaf.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cz.a.getIntVolatile(oafVar, oaf.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            jnd c = oafVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                jndVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    jndVar = jndVar2;
                }
                zp9 zp9Var = this.b;
                if (jndVar != null) {
                    zp9Var.a = jndVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = oaf.f;
                    while (true) {
                        jnd jndVar3 = (jnd) cz.a.getObjectVolatile(oafVar, j5);
                        if (jndVar3 == null) {
                            break;
                        }
                        if (jndVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        nnd.f.getClass();
                        oaf oafVar2 = oafVar;
                        long nanoTime = System.nanoTime() - jndVar3.a;
                        long j6 = nnd.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cz.a;
                            if (unsafe.compareAndSwapObject(oafVar2, oaf.f, jndVar3, (Object) null)) {
                                zp9Var.a = jndVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(oafVar2, j5) == jndVar3);
                        oafVar = oafVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    jnd jndVar4 = (jnd) zp9Var.a;
                    zp9Var.a = null;
                    return jndVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            jndVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h23.run():void");
    }
}
