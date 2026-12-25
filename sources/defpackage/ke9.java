package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class ke9 implements rf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public xs4 i;
    public tf4 j;
    public boolean k;
    public final kcc a = new kcc(0);
    public final yd8 c = new yd8(4096);
    public final SparseArray b = new SparseArray();
    public final ie9 d = new ie9((byte) 0);

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        d24 d24Var;
        ie9 ie9Var = this.d;
        kcc kccVar = ie9Var.b;
        this.j.getClass();
        long j5 = ((vg3) sf4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !ie9Var.d) {
            yd8 yd8Var = ie9Var.c;
            if (!ie9Var.f) {
                vg3 vg3Var = (vg3) sf4Var;
                long j7 = vg3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (vg3Var.d != j8) {
                    u41Var.a = j8;
                    return 1;
                }
                yd8Var.K(min);
                vg3Var.f = 0;
                vg3Var.h(yd8Var.a, 0, min, false);
                int i2 = yd8Var.b;
                int i3 = yd8Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (ie9.b(i3, yd8Var.a) == 442) {
                        yd8Var.N(i3 + 4);
                        long c = ie9.c(yd8Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                ie9Var.h = j6;
                ie9Var.f = true;
                return 0;
            } else if (ie9Var.h == -9223372036854775807L) {
                ie9Var.a((vg3) sf4Var);
                return 0;
            } else if (!ie9Var.e) {
                vg3 vg3Var2 = (vg3) sf4Var;
                int min2 = (int) Math.min(20000L, vg3Var2.c);
                if (vg3Var2.d != 0) {
                    u41Var.a = 0L;
                    return 1;
                }
                yd8Var.K(min2);
                vg3Var2.f = 0;
                vg3Var2.h(yd8Var.a, 0, min2, false);
                int i4 = yd8Var.b;
                int i5 = yd8Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (ie9.b(i4, yd8Var.a) == 442) {
                        yd8Var.N(i4 + 4);
                        long c2 = ie9.c(yd8Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                ie9Var.g = j6;
                ie9Var.e = true;
                return 0;
            } else {
                long j9 = ie9Var.g;
                if (j9 == -9223372036854775807L) {
                    ie9Var.a((vg3) sf4Var);
                    return 0;
                }
                ie9Var.i = kccVar.c(ie9Var.h) - kccVar.b(j9);
                ie9Var.a((vg3) sf4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = ie9Var.i;
            if (j10 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                xs4 xs4Var = new xs4(new h5g((byte) 14), new yi4(kccVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = xs4Var;
                this.j.z1(xs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.z1(new kf0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        xs4 xs4Var2 = this.i;
        if (xs4Var2 != null && xs4Var2.c != null) {
            return xs4Var2.a((vg3) sf4Var, u41Var);
        }
        vg3 vg3Var3 = (vg3) sf4Var;
        vg3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - vg3Var3.m();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        yd8 yd8Var2 = this.c;
        if (!vg3Var3.h(yd8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        yd8Var2.N(r2);
        int m = yd8Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            vg3Var3.h(yd8Var2.a, r2, 10, r2);
            yd8Var2.N(9);
            vg3Var3.i((yd8Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            vg3Var3.h(yd8Var2.a, r2, 2, r2);
            yd8Var2.N(r2);
            vg3Var3.i(yd8Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            vg3Var3.i(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            je9 je9Var = (je9) sparseArray.get(i6);
            if (!this.e) {
                if (je9Var == null) {
                    if (i6 == 189) {
                        d24Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = vg3Var3.d;
                    } else if ((m & 224) == 192) {
                        d24Var = new kv7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = vg3Var3.d;
                    } else if ((m & 240) == 224) {
                        d24Var = new gq5(null, "video/mp2p");
                        this.g = r3;
                        this.h = vg3Var3.d;
                    } else {
                        d24Var = null;
                    }
                    if (d24Var != null) {
                        d24Var.g(this.j, new iqc(i6, 256));
                        je9Var = new je9(d24Var, this.a);
                        sparseArray.put(i6, je9Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (vg3Var3.d > j4) {
                    this.e = r3;
                    this.j.Z();
                }
            }
            vg3Var3.h(yd8Var2.a, r2, 2, r2);
            yd8Var2.N(r2);
            int H = yd8Var2.H() + 6;
            if (je9Var == null) {
                vg3Var3.i(H, r2);
                return r2;
            }
            yd8Var2.K(H);
            vg3Var3.f(yd8Var2.a, r2, H, r2);
            yd8Var2.N(6);
            d24 d24Var2 = je9Var.a;
            bh1 bh1Var = je9Var.c;
            yd8Var2.k(r2, 3, bh1Var.b);
            bh1Var.l(r2);
            bh1Var.n(8);
            je9Var.d = bh1Var.e();
            je9Var.e = bh1Var.e();
            bh1Var.n(6);
            yd8Var2.k(r2, bh1Var.f(8), bh1Var.b);
            bh1Var.l(r2);
            kcc kccVar2 = je9Var.b;
            if (je9Var.d) {
                bh1Var.n(4);
                bh1Var.n(r3);
                bh1Var.n(r3);
                long f = (bh1Var.f(3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15);
                bh1Var.n(r3);
                if (!je9Var.f && je9Var.e) {
                    bh1Var.n(4);
                    bh1Var.n(r3);
                    bh1Var.n(r3);
                    bh1Var.n(r3);
                    kccVar2.b((bh1Var.f(3) << 30) | (bh1Var.f(15) << 15) | bh1Var.f(15));
                    je9Var.f = r3;
                }
                j3 = kccVar2.b(f);
            } else {
                j3 = j;
            }
            d24Var2.f(4, j3);
            d24Var2.a(yd8Var2);
            d24Var2.d();
            yd8Var2.M(yd8Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        byte[] bArr = new byte[14];
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            vg3Var.a(bArr[13] & 7, false);
            vg3Var.h(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        kcc kccVar = this.a;
        boolean z2 = true;
        if (kccVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = kccVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            kccVar.g(j2);
        }
        xs4 xs4Var = this.i;
        if (xs4Var != null) {
            xs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                je9 je9Var = (je9) sparseArray.valueAt(i);
                je9Var.f = false;
                je9Var.a.c();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.j = tf4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((je9) sparseArray.valueAt(i)).a.e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
