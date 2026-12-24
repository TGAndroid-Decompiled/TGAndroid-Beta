package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class f03 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(f03.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(f03.class.getDeclaredField("workerCtl$volatile"));
    public final thd a;
    public final mj9 b;
    public g03 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final h03 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public f03(h03 h03Var, int i) {
        this.n = h03Var;
        setDaemon(true);
        setContextClassLoader(h03.class.getClassLoader());
        this.a = new thd();
        this.b = new Object();
        this.c = g03.d;
        this.nextParkedWorker = h03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final jwb a(boolean z) {
        jwb e;
        jwb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        g03 g03Var = this.c;
        h03 h03Var = this.n;
        jwb jwbVar = null;
        boolean z2 = true;
        thd thdVar = this.a;
        g03 g03Var2 = g03.a;
        if (g03Var != g03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h03.r;
            do {
                j = atomicLongFieldUpdater.get(h03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    thdVar.getClass();
                    long j2 = thd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        jwb jwbVar2 = (jwb) unsafe.getObjectVolatile(thdVar, j2);
                        if (jwbVar2 == null || !jwbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(thdVar, thd.f, jwbVar2, (Object) null)) {
                                jwbVar = jwbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(thdVar, j2) == jwbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(thdVar, thd.e);
                    int intVolatile2 = unsafe.getIntVolatile(thdVar, thd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(thdVar, thd.d) != 0) {
                            intVolatile2--;
                            jwb c = thdVar.c(intVolatile2, true);
                            if (c != null) {
                                jwbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (jwbVar == null) {
                        jwb jwbVar3 = (jwb) h03Var.f.d();
                        if (jwbVar3 == null) {
                            return i(1);
                        }
                        return jwbVar3;
                    }
                    return jwbVar;
                }
            } while (!h03.r.compareAndSet(h03Var, j, j - 4398046511104L));
            this.c = g03Var2;
        }
        if (z) {
            if (d(h03Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            thdVar.getClass();
            jwb jwbVar4 = (jwb) cy.a(thd.f, thdVar, null);
            if (jwbVar4 == null) {
                jwbVar4 = thdVar.b();
            }
            if (jwbVar4 != null) {
                return jwbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            jwb e3 = e();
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

    public final jwb e() {
        int d = d(2);
        h03 h03Var = this.n;
        j65 j65Var = h03Var.f;
        j65 j65Var2 = h03Var.e;
        if (d == 0) {
            jwb jwbVar = (jwb) j65Var2.d();
            if (jwbVar != null) {
                return jwbVar;
            }
            return (jwb) j65Var.d();
        }
        jwb jwbVar2 = (jwb) j65Var.d();
        if (jwbVar2 != null) {
            return jwbVar2;
        }
        return (jwb) j65Var2.d();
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

    public final boolean h(g03 g03Var) {
        boolean z;
        g03 g03Var2 = this.c;
        if (g03Var2 == g03.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            h03.r.addAndGet(this.n, 4398046511104L);
        }
        if (g03Var2 != g03Var) {
            this.c = g03Var;
        }
        return z;
    }

    public final jwb i(int i) {
        int i2;
        long j;
        boolean z;
        jwb jwbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = h03.r;
        h03 h03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(h03Var) & 2097151);
        jwb jwbVar2 = null;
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
            f03 f03Var = (f03) h03Var.h.b(d);
            if (f03Var != null && f03Var != this) {
                thd thdVar = f03Var.a;
                if (i4 == 3) {
                    jwbVar = thdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    thdVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(thdVar, thd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(thdVar, thd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(thdVar, thd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            jwb c = thdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                jwbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    jwbVar = jwbVar2;
                }
                mj9 mj9Var = this.b;
                if (jwbVar != null) {
                    mj9Var.a = jwbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = thd.f;
                    while (true) {
                        jwb jwbVar3 = (jwb) cy.a.getObjectVolatile(thdVar, j5);
                        if (jwbVar3 == null) {
                            break;
                        }
                        if (jwbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        nwb.f.getClass();
                        thd thdVar2 = thdVar;
                        long nanoTime = System.nanoTime() - jwbVar3.a;
                        long j6 = nwb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(thdVar2, thd.f, jwbVar3, (Object) null)) {
                                mj9Var.a = jwbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(thdVar2, j5) == jwbVar3);
                        thdVar = thdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    jwb jwbVar4 = (jwb) mj9Var.a;
                    mj9Var.a = null;
                    return jwbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            jwbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f03.run():void");
    }
}
