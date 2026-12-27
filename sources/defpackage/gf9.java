package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class gf9 implements mf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public rs4 i;
    public of4 j;
    public boolean k;
    public final ywd a = new ywd(0);
    public final te8 c = new te8(4096);
    public final SparseArray b = new SparseArray();
    public final ef9 d = new ef9((byte) 0);

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        z14 z14Var;
        ef9 ef9Var = this.d;
        ywd ywdVar = ef9Var.b;
        this.j.getClass();
        long j5 = ((pg3) nf4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !ef9Var.d) {
            te8 te8Var = ef9Var.c;
            if (!ef9Var.f) {
                pg3 pg3Var = (pg3) nf4Var;
                long j7 = pg3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (pg3Var.d != j8) {
                    q41Var.a = j8;
                    return 1;
                }
                te8Var.K(min);
                pg3Var.f = 0;
                pg3Var.e(te8Var.a, 0, min, false);
                int i2 = te8Var.b;
                int i3 = te8Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (ef9.b(i3, te8Var.a) == 442) {
                        te8Var.N(i3 + 4);
                        long c = ef9.c(te8Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                ef9Var.h = j6;
                ef9Var.f = true;
                return 0;
            } else if (ef9Var.h == -9223372036854775807L) {
                ef9Var.a((pg3) nf4Var);
                return 0;
            } else if (!ef9Var.e) {
                pg3 pg3Var2 = (pg3) nf4Var;
                int min2 = (int) Math.min(20000L, pg3Var2.c);
                if (pg3Var2.d != 0) {
                    q41Var.a = 0L;
                    return 1;
                }
                te8Var.K(min2);
                pg3Var2.f = 0;
                pg3Var2.e(te8Var.a, 0, min2, false);
                int i4 = te8Var.b;
                int i5 = te8Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (ef9.b(i4, te8Var.a) == 442) {
                        te8Var.N(i4 + 4);
                        long c2 = ef9.c(te8Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                ef9Var.g = j6;
                ef9Var.e = true;
                return 0;
            } else {
                long j9 = ef9Var.g;
                if (j9 == -9223372036854775807L) {
                    ef9Var.a((pg3) nf4Var);
                    return 0;
                }
                ef9Var.i = ywdVar.c(ef9Var.h) - ywdVar.b(j9);
                ef9Var.a((pg3) nf4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = ef9Var.i;
            if (j10 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                rs4 rs4Var = new rs4(new wph((byte) 14), new ti4(ywdVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = rs4Var;
                this.j.F0(rs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.F0(new if0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        rs4 rs4Var2 = this.i;
        if (rs4Var2 != null && rs4Var2.c != null) {
            return rs4Var2.a((pg3) nf4Var, q41Var);
        }
        pg3 pg3Var3 = (pg3) nf4Var;
        pg3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - pg3Var3.h();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        te8 te8Var2 = this.c;
        if (!pg3Var3.e(te8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        te8Var2.N(r2);
        int m = te8Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            pg3Var3.e(te8Var2.a, r2, 10, r2);
            te8Var2.N(9);
            pg3Var3.j((te8Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            pg3Var3.e(te8Var2.a, r2, 2, r2);
            te8Var2.N(r2);
            pg3Var3.j(te8Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            pg3Var3.j(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            ff9 ff9Var = (ff9) sparseArray.get(i6);
            if (!this.e) {
                if (ff9Var == null) {
                    if (i6 == 189) {
                        z14Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = pg3Var3.d;
                    } else if ((m & 224) == 192) {
                        z14Var = new uv7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = pg3Var3.d;
                    } else if ((m & 240) == 224) {
                        z14Var = new bq5(null, "video/mp2p");
                        this.g = r3;
                        this.h = pg3Var3.d;
                    } else {
                        z14Var = null;
                    }
                    if (z14Var != null) {
                        z14Var.g(this.j, new vae(i6, 256));
                        ff9Var = new ff9(z14Var, this.a);
                        sparseArray.put(i6, ff9Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (pg3Var3.d > j4) {
                    this.e = r3;
                    this.j.S();
                }
            }
            pg3Var3.e(te8Var2.a, r2, 2, r2);
            te8Var2.N(r2);
            int H = te8Var2.H() + 6;
            if (ff9Var == null) {
                pg3Var3.j(H, r2);
                return r2;
            }
            te8Var2.K(H);
            pg3Var3.d(te8Var2.a, r2, H, r2);
            te8Var2.N(6);
            z14 z14Var2 = ff9Var.a;
            xg1 xg1Var = ff9Var.c;
            te8Var2.k(r2, 3, xg1Var.b);
            xg1Var.l(r2);
            xg1Var.n(8);
            ff9Var.d = xg1Var.e();
            ff9Var.e = xg1Var.e();
            xg1Var.n(6);
            te8Var2.k(r2, xg1Var.f(8), xg1Var.b);
            xg1Var.l(r2);
            ywd ywdVar2 = ff9Var.b;
            if (ff9Var.d) {
                xg1Var.n(4);
                xg1Var.n(r3);
                xg1Var.n(r3);
                long f = (xg1Var.f(3) << 30) | (xg1Var.f(15) << 15) | xg1Var.f(15);
                xg1Var.n(r3);
                if (!ff9Var.f && ff9Var.e) {
                    xg1Var.n(4);
                    xg1Var.n(r3);
                    xg1Var.n(r3);
                    xg1Var.n(r3);
                    ywdVar2.b((xg1Var.f(3) << 30) | (xg1Var.f(15) << 15) | xg1Var.f(15));
                    ff9Var.f = r3;
                }
                j3 = ywdVar2.b(f);
            } else {
                j3 = j;
            }
            z14Var2.f(4, j3);
            z14Var2.a(te8Var2);
            z14Var2.d();
            te8Var2.M(te8Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        byte[] bArr = new byte[14];
        pg3 pg3Var = (pg3) nf4Var;
        pg3Var.e(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            pg3Var.a(bArr[13] & 7, false);
            pg3Var.e(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        ywd ywdVar = this.a;
        boolean z2 = true;
        if (ywdVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = ywdVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            ywdVar.g(j2);
        }
        rs4 rs4Var = this.i;
        if (rs4Var != null) {
            rs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ff9 ff9Var = (ff9) sparseArray.valueAt(i);
                ff9Var.f = false;
                ff9Var.a.c();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.j = of4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((ff9) sparseArray.valueAt(i)).a.e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
