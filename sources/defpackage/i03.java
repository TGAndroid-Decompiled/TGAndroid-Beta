package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class i03 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final fed a;
    public final oh9 b;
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
        this.a = new fed();
        this.b = new Object();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final wtb a(boolean z) {
        wtb e;
        wtb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        wtb wtbVar = null;
        boolean z2 = true;
        fed fedVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    fedVar.getClass();
                    long j2 = fed.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        wtb wtbVar2 = (wtb) unsafe.getObjectVolatile(fedVar, j2);
                        if (wtbVar2 == null || !wtbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(fedVar, fed.f, wtbVar2, (Object) null)) {
                                wtbVar = wtbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(fedVar, j2) == wtbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(fedVar, fed.e);
                    int intVolatile2 = unsafe.getIntVolatile(fedVar, fed.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(fedVar, fed.d) != 0) {
                            intVolatile2--;
                            wtb c = fedVar.c(intVolatile2, true);
                            if (c != null) {
                                wtbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (wtbVar == null) {
                        wtb wtbVar3 = (wtb) k03Var.f.d();
                        if (wtbVar3 == null) {
                            return i(1);
                        }
                        return wtbVar3;
                    }
                    return wtbVar;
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
            fedVar.getClass();
            wtb wtbVar4 = (wtb) cy.a(fed.f, fedVar, null);
            if (wtbVar4 == null) {
                wtbVar4 = fedVar.b();
            }
            if (wtbVar4 != null) {
                return wtbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            wtb e3 = e();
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

    public final wtb e() {
        int d = d(2);
        k03 k03Var = this.n;
        x55 x55Var = k03Var.f;
        x55 x55Var2 = k03Var.e;
        if (d == 0) {
            wtb wtbVar = (wtb) x55Var2.d();
            if (wtbVar != null) {
                return wtbVar;
            }
            return (wtb) x55Var.d();
        }
        wtb wtbVar2 = (wtb) x55Var.d();
        if (wtbVar2 != null) {
            return wtbVar2;
        }
        return (wtb) x55Var2.d();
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

    public final wtb i(int i) {
        int i2;
        long j;
        boolean z;
        wtb wtbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        wtb wtbVar2 = null;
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
                fed fedVar = i03Var.a;
                if (i4 == 3) {
                    wtbVar = fedVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    fedVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(fedVar, fed.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(fedVar, fed.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(fedVar, fed.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            wtb c = fedVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                wtbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    wtbVar = wtbVar2;
                }
                oh9 oh9Var = this.b;
                if (wtbVar != null) {
                    oh9Var.a = wtbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = fed.f;
                    while (true) {
                        wtb wtbVar3 = (wtb) cy.a.getObjectVolatile(fedVar, j5);
                        if (wtbVar3 == null) {
                            break;
                        }
                        if (wtbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        aub.f.getClass();
                        fed fedVar2 = fedVar;
                        long nanoTime = System.nanoTime() - wtbVar3.a;
                        long j6 = aub.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(fedVar2, fed.f, wtbVar3, (Object) null)) {
                                oh9Var.a = wtbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(fedVar2, j5) == wtbVar3);
                        fedVar = fedVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    wtb wtbVar4 = (wtb) oh9Var.a;
                    oh9Var.a = null;
                    return wtbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            wtbVar2 = null;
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
