package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class i03 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final wdd a;
    public final lh9 b;
    public j03 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final k03 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public i03(k03 k03Var, int i) {
        this.n = k03Var;
        setDaemon(true);
        setContextClassLoader(k03.class.getClassLoader());
        this.a = new wdd();
        this.b = new Object();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ptb a(boolean z) {
        ptb e;
        ptb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        ptb ptbVar = null;
        boolean z2 = true;
        wdd wddVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    wddVar.getClass();
                    long j2 = wdd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        ptb ptbVar2 = (ptb) unsafe.getObjectVolatile(wddVar, j2);
                        if (ptbVar2 == null || !ptbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(wddVar, wdd.f, ptbVar2, (Object) null)) {
                                ptbVar = ptbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(wddVar, j2) == ptbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(wddVar, wdd.e);
                    int intVolatile2 = unsafe.getIntVolatile(wddVar, wdd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(wddVar, wdd.d) != 0) {
                            intVolatile2--;
                            ptb c = wddVar.c(intVolatile2, true);
                            if (c != null) {
                                ptbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (ptbVar == null) {
                        ptb ptbVar3 = (ptb) k03Var.f.d();
                        if (ptbVar3 == null) {
                            return i(1);
                        }
                        return ptbVar3;
                    }
                    return ptbVar;
                }
            } while (!k03.r.compareAndSet(k03Var, j, j - 4398046511104L));
            this.c = j03Var2;
        }
        if (z) {
            if (d(k03Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            wddVar.getClass();
            ptb ptbVar4 = (ptb) cy.a(wdd.f, wddVar, null);
            if (ptbVar4 == null) {
                ptbVar4 = wddVar.b();
            }
            if (ptbVar4 != null) {
                return ptbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ptb e3 = e();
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

    public final ptb e() {
        int d = d(2);
        k03 k03Var = this.n;
        v55 v55Var = k03Var.f;
        v55 v55Var2 = k03Var.e;
        if (d == 0) {
            ptb ptbVar = (ptb) v55Var2.d();
            if (ptbVar != null) {
                return ptbVar;
            }
            return (ptb) v55Var.d();
        }
        ptb ptbVar2 = (ptb) v55Var.d();
        if (ptbVar2 != null) {
            return ptbVar2;
        }
        return (ptb) v55Var2.d();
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

    public final boolean h(j03 j03Var) {
        boolean z;
        j03 j03Var2 = this.c;
        if (j03Var2 == j03.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k03.r.addAndGet(this.n, 4398046511104L);
        }
        if (j03Var2 != j03Var) {
            this.c = j03Var;
        }
        return z;
    }

    public final ptb i(int i) {
        int i2;
        long j;
        boolean z;
        ptb ptbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        ptb ptbVar2 = null;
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
            i03 i03Var = (i03) k03Var.h.b(d);
            if (i03Var != null && i03Var != this) {
                wdd wddVar = i03Var.a;
                if (i4 == 3) {
                    ptbVar = wddVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    wddVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(wddVar, wdd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(wddVar, wdd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(wddVar, wdd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            ptb c = wddVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                ptbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    ptbVar = ptbVar2;
                }
                lh9 lh9Var = this.b;
                if (ptbVar != null) {
                    lh9Var.a = ptbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = wdd.f;
                    while (true) {
                        ptb ptbVar3 = (ptb) cy.a.getObjectVolatile(wddVar, j5);
                        if (ptbVar3 == null) {
                            break;
                        }
                        if (ptbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        ttb.f.getClass();
                        wdd wddVar2 = wddVar;
                        long nanoTime = System.nanoTime() - ptbVar3.a;
                        long j6 = ttb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(wddVar2, wdd.f, ptbVar3, (Object) null)) {
                                lh9Var.a = ptbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(wddVar2, j5) == ptbVar3);
                        wddVar = wddVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    ptb ptbVar4 = (ptb) lh9Var.a;
                    lh9Var.a = null;
                    return ptbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            ptbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i03.run():void");
    }
}
