package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class i03 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final jed a;
    public final rh9 b;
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
        this.a = new jed();
        this.b = new Object();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final cub a(boolean z) {
        cub e;
        cub e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        cub cubVar = null;
        boolean z2 = true;
        jed jedVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    jedVar.getClass();
                    long j2 = jed.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        cub cubVar2 = (cub) unsafe.getObjectVolatile(jedVar, j2);
                        if (cubVar2 == null || !cubVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(jedVar, jed.f, cubVar2, (Object) null)) {
                                cubVar = cubVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(jedVar, j2) == cubVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(jedVar, jed.e);
                    int intVolatile2 = unsafe.getIntVolatile(jedVar, jed.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(jedVar, jed.d) != 0) {
                            intVolatile2--;
                            cub c = jedVar.c(intVolatile2, true);
                            if (c != null) {
                                cubVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (cubVar == null) {
                        cub cubVar3 = (cub) k03Var.f.d();
                        if (cubVar3 == null) {
                            return i(1);
                        }
                        return cubVar3;
                    }
                    return cubVar;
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
            jedVar.getClass();
            cub cubVar4 = (cub) cy.a(jed.f, jedVar, null);
            if (cubVar4 == null) {
                cubVar4 = jedVar.b();
            }
            if (cubVar4 != null) {
                return cubVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            cub e3 = e();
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

    public final cub e() {
        int d = d(2);
        k03 k03Var = this.n;
        a65 a65Var = k03Var.f;
        a65 a65Var2 = k03Var.e;
        if (d == 0) {
            cub cubVar = (cub) a65Var2.d();
            if (cubVar != null) {
                return cubVar;
            }
            return (cub) a65Var.d();
        }
        cub cubVar2 = (cub) a65Var.d();
        if (cubVar2 != null) {
            return cubVar2;
        }
        return (cub) a65Var2.d();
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

    public final cub i(int i) {
        int i2;
        long j;
        boolean z;
        cub cubVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        cub cubVar2 = null;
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
                jed jedVar = i03Var.a;
                if (i4 == 3) {
                    cubVar = jedVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    jedVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(jedVar, jed.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(jedVar, jed.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(jedVar, jed.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            cub c = jedVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                cubVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    cubVar = cubVar2;
                }
                rh9 rh9Var = this.b;
                if (cubVar != null) {
                    rh9Var.a = cubVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = jed.f;
                    while (true) {
                        cub cubVar3 = (cub) cy.a.getObjectVolatile(jedVar, j5);
                        if (cubVar3 == null) {
                            break;
                        }
                        if (cubVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        gub.f.getClass();
                        jed jedVar2 = jedVar;
                        long nanoTime = System.nanoTime() - cubVar3.a;
                        long j6 = gub.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(jedVar2, jed.f, cubVar3, (Object) null)) {
                                rh9Var.a = cubVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(jedVar2, j5) == cubVar3);
                        jedVar = jedVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    cub cubVar4 = (cub) rh9Var.a;
                    rh9Var.a = null;
                    return cubVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            cubVar2 = null;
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
