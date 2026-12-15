package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class t69 implements za4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public yn4 i;
    public bb4 j;
    public boolean k;
    public final u2c a = new u2c(0);
    public final p68 c = new p68(4096);
    public final SparseArray b = new SparseArray();
    public final r69 d = new r69((byte) 0);

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        zx3 zx3Var;
        r69 r69Var = this.d;
        u2c u2cVar = r69Var.b;
        this.j.getClass();
        long j5 = ((yd3) ab4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !r69Var.d) {
            p68 p68Var = r69Var.c;
            if (!r69Var.f) {
                yd3 yd3Var = (yd3) ab4Var;
                long j7 = yd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (yd3Var.d != j8) {
                    e31Var.a = j8;
                    return 1;
                }
                p68Var.K(min);
                yd3Var.f = 0;
                yd3Var.f(p68Var.a, 0, min, false);
                int i2 = p68Var.b;
                int i3 = p68Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (r69.b(i3, p68Var.a) == 442) {
                        p68Var.N(i3 + 4);
                        long c = r69.c(p68Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                r69Var.h = j6;
                r69Var.f = true;
                return 0;
            } else if (r69Var.h == -9223372036854775807L) {
                r69Var.a((yd3) ab4Var);
                return 0;
            } else if (!r69Var.e) {
                yd3 yd3Var2 = (yd3) ab4Var;
                int min2 = (int) Math.min(20000L, yd3Var2.c);
                if (yd3Var2.d != 0) {
                    e31Var.a = 0L;
                    return 1;
                }
                p68Var.K(min2);
                yd3Var2.f = 0;
                yd3Var2.f(p68Var.a, 0, min2, false);
                int i4 = p68Var.b;
                int i5 = p68Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (r69.b(i4, p68Var.a) == 442) {
                        p68Var.N(i4 + 4);
                        long c2 = r69.c(p68Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                r69Var.g = j6;
                r69Var.e = true;
                return 0;
            } else {
                long j9 = r69Var.g;
                if (j9 == -9223372036854775807L) {
                    r69Var.a((yd3) ab4Var);
                    return 0;
                }
                r69Var.i = u2cVar.c(r69Var.h) - u2cVar.b(j9);
                r69Var.a((yd3) ab4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = r69Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                yn4 yn4Var = new yn4(new Object(), new vt4(u2cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = yn4Var;
                this.j.w0(yn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.w0(new zd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        yn4 yn4Var2 = this.i;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((yd3) ab4Var, e31Var);
        }
        yd3 yd3Var3 = (yd3) ab4Var;
        yd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - yd3Var3.g();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        p68 p68Var2 = this.c;
        if (!yd3Var3.f(p68Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        p68Var2.N(r2);
        int m = p68Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            yd3Var3.f(p68Var2.a, r2, 10, r2);
            p68Var2.N(9);
            yd3Var3.l((p68Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            yd3Var3.f(p68Var2.a, r2, 2, r2);
            p68Var2.N(r2);
            yd3Var3.l(p68Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            yd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            s69 s69Var = (s69) sparseArray.get(i6);
            if (!this.e) {
                if (s69Var == null) {
                    if (i6 == 189) {
                        zx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 224) == 192) {
                        zx3Var = new lo7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = yd3Var3.d;
                    } else if ((m & 240) == 224) {
                        zx3Var = new gk5(null, "video/mp2p");
                        this.g = r3;
                        this.h = yd3Var3.d;
                    } else {
                        zx3Var = null;
                    }
                    if (zx3Var != null) {
                        zx3Var.h(this.j, new mgc(i6, 256));
                        s69Var = new s69(zx3Var, this.a);
                        sparseArray.put(i6, s69Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (yd3Var3.d > j4) {
                    this.e = r3;
                    this.j.C();
                }
            }
            yd3Var3.f(p68Var2.a, r2, 2, r2);
            p68Var2.N(r2);
            int H = p68Var2.H() + 6;
            if (s69Var == null) {
                yd3Var3.l(H, r2);
                return r2;
            }
            p68Var2.K(H);
            yd3Var3.d(p68Var2.a, r2, H, r2);
            p68Var2.N(6);
            zx3 zx3Var2 = s69Var.a;
            nf1 nf1Var = s69Var.c;
            p68Var2.k(r2, 3, nf1Var.b);
            nf1Var.l(r2);
            nf1Var.n(8);
            s69Var.d = nf1Var.e();
            s69Var.e = nf1Var.e();
            nf1Var.n(6);
            p68Var2.k(r2, nf1Var.f(8), nf1Var.b);
            nf1Var.l(r2);
            u2c u2cVar2 = s69Var.b;
            if (s69Var.d) {
                nf1Var.n(4);
                nf1Var.n(r3);
                nf1Var.n(r3);
                long f = (nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
                nf1Var.n(r3);
                if (!s69Var.f && s69Var.e) {
                    nf1Var.n(4);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    nf1Var.n(r3);
                    u2cVar2.b((nf1Var.f(3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                    s69Var.f = r3;
                }
                j3 = u2cVar2.b(f);
            } else {
                j3 = j;
            }
            zx3Var2.g(4, j3);
            zx3Var2.b(p68Var2);
            zx3Var2.e();
            p68Var2.M(p68Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        byte[] bArr = new byte[14];
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            yd3Var.a(bArr[13] & 7, false);
            yd3Var.f(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        u2c u2cVar = this.a;
        boolean z2 = true;
        if (u2cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = u2cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            u2cVar.g(j2);
        }
        yn4 yn4Var = this.i;
        if (yn4Var != null) {
            yn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                s69 s69Var = (s69) sparseArray.valueAt(i);
                s69Var.f = false;
                s69Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.j = bb4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((s69) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
