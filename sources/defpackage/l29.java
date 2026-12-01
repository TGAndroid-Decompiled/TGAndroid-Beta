package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class l29 implements k94 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public bm4 i;
    public m94 j;
    public boolean k;
    public final zxb a = new zxb(0);
    public final n28 c = new n28(4096);
    public final SparseArray b = new SparseArray();
    public final j29 d = new j29((byte) 0);

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        jw3 jw3Var;
        j29 j29Var = this.d;
        zxb zxbVar = j29Var.b;
        this.j.getClass();
        long j5 = ((ic3) l94Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !j29Var.d) {
            n28 n28Var = j29Var.c;
            if (!j29Var.f) {
                ic3 ic3Var = (ic3) l94Var;
                long j7 = ic3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (ic3Var.d != j8) {
                    h21Var.a = j8;
                    return 1;
                }
                n28Var.K(min);
                ic3Var.f = 0;
                ic3Var.d(n28Var.a, 0, min, false);
                int i2 = n28Var.b;
                int i3 = n28Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (j29.b(i3, n28Var.a) == 442) {
                        n28Var.N(i3 + 4);
                        long c = j29.c(n28Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                j29Var.h = j6;
                j29Var.f = true;
                return 0;
            } else if (j29Var.h == -9223372036854775807L) {
                j29Var.a((ic3) l94Var);
                return 0;
            } else if (!j29Var.e) {
                ic3 ic3Var2 = (ic3) l94Var;
                int min2 = (int) Math.min(20000L, ic3Var2.c);
                if (ic3Var2.d != 0) {
                    h21Var.a = 0L;
                    return 1;
                }
                n28Var.K(min2);
                ic3Var2.f = 0;
                ic3Var2.d(n28Var.a, 0, min2, false);
                int i4 = n28Var.b;
                int i5 = n28Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (j29.b(i4, n28Var.a) == 442) {
                        n28Var.N(i4 + 4);
                        long c2 = j29.c(n28Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                j29Var.g = j6;
                j29Var.e = true;
                return 0;
            } else {
                long j9 = j29Var.g;
                if (j9 == -9223372036854775807L) {
                    j29Var.a((ic3) l94Var);
                    return 0;
                }
                j29Var.i = zxbVar.c(j29Var.h) - zxbVar.b(j9);
                j29Var.a((ic3) l94Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = j29Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                bm4 bm4Var = new bm4(new Object(), new jl4(zxbVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = bm4Var;
                this.j.f0(bm4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.f0(new ad0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        bm4 bm4Var2 = this.i;
        if (bm4Var2 != null && bm4Var2.c != null) {
            return bm4Var2.a((ic3) l94Var, h21Var);
        }
        ic3 ic3Var3 = (ic3) l94Var;
        ic3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - ic3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        n28 n28Var2 = this.c;
        if (!ic3Var3.d(n28Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        n28Var2.N(r2);
        int m = n28Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            ic3Var3.d(n28Var2.a, r2, 10, r2);
            n28Var2.N(9);
            ic3Var3.l((n28Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            ic3Var3.d(n28Var2.a, r2, 2, r2);
            n28Var2.N(r2);
            ic3Var3.l(n28Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            ic3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            k29 k29Var = (k29) sparseArray.get(i6);
            if (!this.e) {
                if (k29Var == null) {
                    if (i6 == 189) {
                        jw3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = ic3Var3.d;
                    } else if ((m & 224) == 192) {
                        jw3Var = new ol7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = ic3Var3.d;
                    } else if ((m & 240) == 224) {
                        jw3Var = new yg5(null, "video/mp2p");
                        this.g = r3;
                        this.h = ic3Var3.d;
                    } else {
                        jw3Var = null;
                    }
                    if (jw3Var != null) {
                        jw3Var.h(this.j, new qbc(i6, 256));
                        k29Var = new k29(jw3Var, this.a);
                        sparseArray.put(i6, k29Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (ic3Var3.d > j4) {
                    this.e = r3;
                    this.j.B();
                }
            }
            ic3Var3.d(n28Var2.a, r2, 2, r2);
            n28Var2.N(r2);
            int H = n28Var2.H() + 6;
            if (k29Var == null) {
                ic3Var3.l(H, r2);
                return r2;
            }
            n28Var2.K(H);
            ic3Var3.c(n28Var2.a, r2, H, r2);
            n28Var2.N(6);
            jw3 jw3Var2 = k29Var.a;
            ne1 ne1Var = k29Var.c;
            n28Var2.k(r2, 3, ne1Var.b);
            ne1Var.l(r2);
            ne1Var.n(8);
            k29Var.d = ne1Var.e();
            k29Var.e = ne1Var.e();
            ne1Var.n(6);
            n28Var2.k(r2, ne1Var.f(8), ne1Var.b);
            ne1Var.l(r2);
            zxb zxbVar2 = k29Var.b;
            if (k29Var.d) {
                ne1Var.n(4);
                ne1Var.n(r3);
                ne1Var.n(r3);
                long f = (ne1Var.f(3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15);
                ne1Var.n(r3);
                if (!k29Var.f && k29Var.e) {
                    ne1Var.n(4);
                    ne1Var.n(r3);
                    ne1Var.n(r3);
                    ne1Var.n(r3);
                    zxbVar2.b((ne1Var.f(3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15));
                    k29Var.f = r3;
                }
                j3 = zxbVar2.b(f);
            } else {
                j3 = j;
            }
            jw3Var2.g(4, j3);
            jw3Var2.b(n28Var2);
            jw3Var2.e();
            n28Var2.M(n28Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        byte[] bArr = new byte[14];
        ic3 ic3Var = (ic3) l94Var;
        ic3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ic3Var.a(bArr[13] & 7, false);
            ic3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        zxb zxbVar = this.a;
        boolean z2 = true;
        if (zxbVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = zxbVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            zxbVar.g(j2);
        }
        bm4 bm4Var = this.i;
        if (bm4Var != null) {
            bm4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                k29 k29Var = (k29) sparseArray.valueAt(i);
                k29Var.f = false;
                k29Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.j = m94Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((k29) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final k94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
