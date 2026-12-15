package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class i03 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final hed a;
    public final ph9 b;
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
        this.a = new hed();
        this.b = new Object();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ztb a(boolean z) {
        ztb e;
        ztb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        ztb ztbVar = null;
        boolean z2 = true;
        hed hedVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    hedVar.getClass();
                    long j2 = hed.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        ztb ztbVar2 = (ztb) unsafe.getObjectVolatile(hedVar, j2);
                        if (ztbVar2 == null || !ztbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(hedVar, hed.f, ztbVar2, (Object) null)) {
                                ztbVar = ztbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(hedVar, j2) == ztbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(hedVar, hed.e);
                    int intVolatile2 = unsafe.getIntVolatile(hedVar, hed.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(hedVar, hed.d) != 0) {
                            intVolatile2--;
                            ztb c = hedVar.c(intVolatile2, true);
                            if (c != null) {
                                ztbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (ztbVar == null) {
                        ztb ztbVar3 = (ztb) k03Var.f.d();
                        if (ztbVar3 == null) {
                            return i(1);
                        }
                        return ztbVar3;
                    }
                    return ztbVar;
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
            hedVar.getClass();
            ztb ztbVar4 = (ztb) cy.a(hed.f, hedVar, null);
            if (ztbVar4 == null) {
                ztbVar4 = hedVar.b();
            }
            if (ztbVar4 != null) {
                return ztbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ztb e3 = e();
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

    public final ztb e() {
        int d = d(2);
        k03 k03Var = this.n;
        y55 y55Var = k03Var.f;
        y55 y55Var2 = k03Var.e;
        if (d == 0) {
            ztb ztbVar = (ztb) y55Var2.d();
            if (ztbVar != null) {
                return ztbVar;
            }
            return (ztb) y55Var.d();
        }
        ztb ztbVar2 = (ztb) y55Var.d();
        if (ztbVar2 != null) {
            return ztbVar2;
        }
        return (ztb) y55Var2.d();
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

    public final ztb i(int i) {
        int i2;
        long j;
        boolean z;
        ztb ztbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        ztb ztbVar2 = null;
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
                hed hedVar = i03Var.a;
                if (i4 == 3) {
                    ztbVar = hedVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    hedVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(hedVar, hed.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(hedVar, hed.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(hedVar, hed.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            ztb c = hedVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                ztbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    ztbVar = ztbVar2;
                }
                ph9 ph9Var = this.b;
                if (ztbVar != null) {
                    ph9Var.a = ztbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = hed.f;
                    while (true) {
                        ztb ztbVar3 = (ztb) cy.a.getObjectVolatile(hedVar, j5);
                        if (ztbVar3 == null) {
                            break;
                        }
                        if (ztbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        dub.f.getClass();
                        hed hedVar2 = hedVar;
                        long nanoTime = System.nanoTime() - ztbVar3.a;
                        long j6 = dub.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(hedVar2, hed.f, ztbVar3, (Object) null)) {
                                ph9Var.a = ztbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(hedVar2, j5) == ztbVar3);
                        hedVar = hedVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    ztb ztbVar4 = (ztb) ph9Var.a;
                    ph9Var.a = null;
                    return ztbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            ztbVar2 = null;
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
