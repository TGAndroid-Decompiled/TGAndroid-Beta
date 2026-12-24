package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class p23 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(p23.class, "workerCtl$volatile");
    public static final long s = ez.a.objectFieldOffset(p23.class.getDeclaredField("workerCtl$volatile"));
    public final jrd a;
    public final fq9 b;
    public q23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final r23 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public p23(r23 r23Var, int i) {
        this.n = r23Var;
        setDaemon(true);
        setContextClassLoader(r23.class.getClassLoader());
        this.a = new jrd();
        this.b = new Object();
        this.c = q23.d;
        this.nextParkedWorker = r23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final e4c a(boolean z) {
        e4c e;
        e4c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        q23 q23Var = this.c;
        r23 r23Var = this.n;
        e4c e4cVar = null;
        boolean z2 = true;
        jrd jrdVar = this.a;
        q23 q23Var2 = q23.a;
        if (q23Var != q23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = r23.r;
            do {
                j = atomicLongFieldUpdater.get(r23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    jrdVar.getClass();
                    long j2 = jrd.f;
                    loop1: while (true) {
                        unsafe = ez.a;
                        e4c e4cVar2 = (e4c) unsafe.getObjectVolatile(jrdVar, j2);
                        if (e4cVar2 == null || !e4cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(jrdVar, jrd.f, e4cVar2, (Object) null)) {
                                e4cVar = e4cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(jrdVar, j2) == e4cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(jrdVar, jrd.e);
                    int intVolatile2 = unsafe.getIntVolatile(jrdVar, jrd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ez.a.getIntVolatile(jrdVar, jrd.d) != 0) {
                            intVolatile2--;
                            e4c c = jrdVar.c(intVolatile2, true);
                            if (c != null) {
                                e4cVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (e4cVar == null) {
                        e4c e4cVar3 = (e4c) r23Var.f.d();
                        if (e4cVar3 == null) {
                            return i(1);
                        }
                        return e4cVar3;
                    }
                    return e4cVar;
                }
            } while (!r23.r.compareAndSet(r23Var, j, j - 4398046511104L));
            this.c = q23Var2;
        }
        if (z) {
            if (d(r23Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            jrdVar.getClass();
            e4c e4cVar4 = (e4c) ez.a(jrd.f, jrdVar, null);
            if (e4cVar4 == null) {
                e4cVar4 = jrdVar.b();
            }
            if (e4cVar4 != null) {
                return e4cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            e4c e3 = e();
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

    public final e4c e() {
        int d = d(2);
        r23 r23Var = this.n;
        xb5 xb5Var = r23Var.f;
        xb5 xb5Var2 = r23Var.e;
        if (d == 0) {
            e4c e4cVar = (e4c) xb5Var2.d();
            if (e4cVar != null) {
                return e4cVar;
            }
            return (e4c) xb5Var.d();
        }
        e4c e4cVar2 = (e4c) xb5Var.d();
        if (e4cVar2 != null) {
            return e4cVar2;
        }
        return (e4c) xb5Var2.d();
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

    public final boolean h(q23 q23Var) {
        boolean z;
        q23 q23Var2 = this.c;
        if (q23Var2 == q23.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            r23.r.addAndGet(this.n, 4398046511104L);
        }
        if (q23Var2 != q23Var) {
            this.c = q23Var;
        }
        return z;
    }

    public final e4c i(int i) {
        int i2;
        long j;
        boolean z;
        e4c e4cVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r23.r;
        r23 r23Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(r23Var) & 2097151);
        e4c e4cVar2 = null;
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
            p23 p23Var = (p23) r23Var.h.b(d);
            if (p23Var != null && p23Var != this) {
                jrd jrdVar = p23Var.a;
                if (i4 == 3) {
                    e4cVar = jrdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    jrdVar.getClass();
                    Unsafe unsafe2 = ez.a;
                    int intVolatile = unsafe2.getIntVolatile(jrdVar, jrd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(jrdVar, jrd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ez.a.getIntVolatile(jrdVar, jrd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            e4c c = jrdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                e4cVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    e4cVar = e4cVar2;
                }
                fq9 fq9Var = this.b;
                if (e4cVar != null) {
                    fq9Var.a = e4cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = jrd.f;
                    while (true) {
                        e4c e4cVar3 = (e4c) ez.a.getObjectVolatile(jrdVar, j5);
                        if (e4cVar3 == null) {
                            break;
                        }
                        if (e4cVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        i4c.f.getClass();
                        jrd jrdVar2 = jrdVar;
                        long nanoTime = System.nanoTime() - e4cVar3.a;
                        long j6 = i4c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ez.a;
                            if (unsafe.compareAndSwapObject(jrdVar2, jrd.f, e4cVar3, (Object) null)) {
                                fq9Var.a = e4cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(jrdVar2, j5) == e4cVar3);
                        jrdVar = jrdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    e4c e4cVar4 = (e4c) fq9Var.a;
                    fq9Var.a = null;
                    return e4cVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            e4cVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p23.run():void");
    }
}
