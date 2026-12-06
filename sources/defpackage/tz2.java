package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class tz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(tz2.class, "workerCtl$volatile");
    public static final long s = wx.a.objectFieldOffset(tz2.class.getDeclaredField("workerCtl$volatile"));
    public final sbd a;
    public final of9 b;
    public uz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final vz2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public tz2(vz2 vz2Var, int i) {
        this.n = vz2Var;
        setDaemon(true);
        setContextClassLoader(vz2.class.getClassLoader());
        this.a = new sbd();
        this.b = new Object();
        this.c = uz2.d;
        this.nextParkedWorker = vz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final mrb a(boolean z) {
        mrb e;
        mrb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        uz2 uz2Var = this.c;
        vz2 vz2Var = this.n;
        mrb mrbVar = null;
        boolean z2 = true;
        sbd sbdVar = this.a;
        uz2 uz2Var2 = uz2.a;
        if (uz2Var != uz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = vz2.r;
            do {
                j = atomicLongFieldUpdater.get(vz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    sbdVar.getClass();
                    long j2 = sbd.f;
                    loop1: while (true) {
                        unsafe = wx.a;
                        mrb mrbVar2 = (mrb) unsafe.getObjectVolatile(sbdVar, j2);
                        if (mrbVar2 == null || !mrbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = wx.a;
                            if (unsafe2.compareAndSwapObject(sbdVar, sbd.f, mrbVar2, (Object) null)) {
                                mrbVar = mrbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(sbdVar, j2) == mrbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(sbdVar, sbd.e);
                    int intVolatile2 = unsafe.getIntVolatile(sbdVar, sbd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && wx.a.getIntVolatile(sbdVar, sbd.d) != 0) {
                            intVolatile2--;
                            mrb c = sbdVar.c(intVolatile2, true);
                            if (c != null) {
                                mrbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (mrbVar == null) {
                        mrb mrbVar3 = (mrb) vz2Var.f.d();
                        if (mrbVar3 == null) {
                            return i(1);
                        }
                        return mrbVar3;
                    }
                    return mrbVar;
                }
            } while (!vz2.r.compareAndSet(vz2Var, j, j - 4398046511104L));
            this.c = uz2Var2;
        }
        if (z) {
            if (d(vz2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            sbdVar.getClass();
            mrb mrbVar4 = (mrb) wx.a(sbd.f, sbdVar, null);
            if (mrbVar4 == null) {
                mrbVar4 = sbdVar.b();
            }
            if (mrbVar4 != null) {
                return mrbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            mrb e3 = e();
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

    public final mrb e() {
        int d = d(2);
        vz2 vz2Var = this.n;
        b45 b45Var = vz2Var.f;
        b45 b45Var2 = vz2Var.e;
        if (d == 0) {
            mrb mrbVar = (mrb) b45Var2.d();
            if (mrbVar != null) {
                return mrbVar;
            }
            return (mrb) b45Var.d();
        }
        mrb mrbVar2 = (mrb) b45Var.d();
        if (mrbVar2 != null) {
            return mrbVar2;
        }
        return (mrb) b45Var2.d();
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

    public final boolean h(uz2 uz2Var) {
        boolean z;
        uz2 uz2Var2 = this.c;
        if (uz2Var2 == uz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            vz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (uz2Var2 != uz2Var) {
            this.c = uz2Var;
        }
        return z;
    }

    public final mrb i(int i) {
        int i2;
        long j;
        boolean z;
        mrb mrbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = vz2.r;
        vz2 vz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(vz2Var) & 2097151);
        mrb mrbVar2 = null;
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
            tz2 tz2Var = (tz2) vz2Var.h.b(d);
            if (tz2Var != null && tz2Var != this) {
                sbd sbdVar = tz2Var.a;
                if (i4 == 3) {
                    mrbVar = sbdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    sbdVar.getClass();
                    Unsafe unsafe2 = wx.a;
                    int intVolatile = unsafe2.getIntVolatile(sbdVar, sbd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(sbdVar, sbd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (wx.a.getIntVolatile(sbdVar, sbd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            mrb c = sbdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                mrbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    mrbVar = mrbVar2;
                }
                of9 of9Var = this.b;
                if (mrbVar != null) {
                    of9Var.a = mrbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = sbd.f;
                    while (true) {
                        mrb mrbVar3 = (mrb) wx.a.getObjectVolatile(sbdVar, j5);
                        if (mrbVar3 == null) {
                            break;
                        }
                        if (mrbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        qrb.f.getClass();
                        sbd sbdVar2 = sbdVar;
                        long nanoTime = System.nanoTime() - mrbVar3.a;
                        long j6 = qrb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = wx.a;
                            if (unsafe.compareAndSwapObject(sbdVar2, sbd.f, mrbVar3, (Object) null)) {
                                of9Var.a = mrbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(sbdVar2, j5) == mrbVar3);
                        sbdVar = sbdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    mrb mrbVar4 = (mrb) of9Var.a;
                    of9Var.a = null;
                    return mrbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            mrbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz2.run():void");
    }
}
