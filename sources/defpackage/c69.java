package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class c69 implements ma4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public ln4 i;
    public oa4 j;
    public boolean k;
    public final i1c a = new i1c(0);
    public final z58 c = new z58(4096);
    public final SparseArray b = new SparseArray();
    public final a69 d = new a69((byte) 0);

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        nx3 nx3Var;
        a69 a69Var = this.d;
        i1c i1cVar = a69Var.b;
        this.j.getClass();
        long j5 = ((md3) na4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !a69Var.d) {
            z58 z58Var = a69Var.c;
            if (!a69Var.f) {
                md3 md3Var = (md3) na4Var;
                long j7 = md3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (md3Var.d != j8) {
                    e31Var.a = j8;
                    return 1;
                }
                z58Var.K(min);
                md3Var.f = 0;
                md3Var.d(z58Var.a, 0, min, false);
                int i2 = z58Var.b;
                int i3 = z58Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (a69.b(i3, z58Var.a) == 442) {
                        z58Var.N(i3 + 4);
                        long c = a69.c(z58Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                a69Var.h = j6;
                a69Var.f = true;
                return 0;
            } else if (a69Var.h == -9223372036854775807L) {
                a69Var.a((md3) na4Var);
                return 0;
            } else if (!a69Var.e) {
                md3 md3Var2 = (md3) na4Var;
                int min2 = (int) Math.min(20000L, md3Var2.c);
                if (md3Var2.d != 0) {
                    e31Var.a = 0L;
                    return 1;
                }
                z58Var.K(min2);
                md3Var2.f = 0;
                md3Var2.d(z58Var.a, 0, min2, false);
                int i4 = z58Var.b;
                int i5 = z58Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (a69.b(i4, z58Var.a) == 442) {
                        z58Var.N(i4 + 4);
                        long c2 = a69.c(z58Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                a69Var.g = j6;
                a69Var.e = true;
                return 0;
            } else {
                long j9 = a69Var.g;
                if (j9 == -9223372036854775807L) {
                    a69Var.a((md3) na4Var);
                    return 0;
                }
                a69Var.i = i1cVar.c(a69Var.h) - i1cVar.b(j9);
                a69Var.a((md3) na4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = a69Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                ln4 ln4Var = new ln4(new Object(), new kt4(i1cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = ln4Var;
                this.j.x0(ln4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.x0(new yd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        ln4 ln4Var2 = this.i;
        if (ln4Var2 != null && ln4Var2.c != null) {
            return ln4Var2.a((md3) na4Var, e31Var);
        }
        md3 md3Var3 = (md3) na4Var;
        md3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - md3Var3.f();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        z58 z58Var2 = this.c;
        if (!md3Var3.d(z58Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        z58Var2.N(r2);
        int m = z58Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            md3Var3.d(z58Var2.a, r2, 10, r2);
            z58Var2.N(9);
            md3Var3.l((z58Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            md3Var3.d(z58Var2.a, r2, 2, r2);
            z58Var2.N(r2);
            md3Var3.l(z58Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            md3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            b69 b69Var = (b69) sparseArray.get(i6);
            if (!this.e) {
                if (b69Var == null) {
                    if (i6 == 189) {
                        nx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = md3Var3.d;
                    } else if ((m & 224) == 192) {
                        nx3Var = new bo7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = md3Var3.d;
                    } else if ((m & 240) == 224) {
                        nx3Var = new mj5(null, "video/mp2p");
                        this.g = r3;
                        this.h = md3Var3.d;
                    } else {
                        nx3Var = null;
                    }
                    if (nx3Var != null) {
                        nx3Var.h(this.j, new yec(i6, 256));
                        b69Var = new b69(nx3Var, this.a);
                        sparseArray.put(i6, b69Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (md3Var3.d > j4) {
                    this.e = r3;
                    this.j.A();
                }
            }
            md3Var3.d(z58Var2.a, r2, 2, r2);
            z58Var2.N(r2);
            int H = z58Var2.H() + 6;
            if (b69Var == null) {
                md3Var3.l(H, r2);
                return r2;
            }
            z58Var2.K(H);
            md3Var3.c(z58Var2.a, r2, H, r2);
            z58Var2.N(6);
            nx3 nx3Var2 = b69Var.a;
            kf1 kf1Var = b69Var.c;
            z58Var2.k(r2, 3, kf1Var.b);
            kf1Var.l(r2);
            kf1Var.n(8);
            b69Var.d = kf1Var.e();
            b69Var.e = kf1Var.e();
            kf1Var.n(6);
            z58Var2.k(r2, kf1Var.f(8), kf1Var.b);
            kf1Var.l(r2);
            i1c i1cVar2 = b69Var.b;
            if (b69Var.d) {
                kf1Var.n(4);
                kf1Var.n(r3);
                kf1Var.n(r3);
                long f = (kf1Var.f(3) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15);
                kf1Var.n(r3);
                if (!b69Var.f && b69Var.e) {
                    kf1Var.n(4);
                    kf1Var.n(r3);
                    kf1Var.n(r3);
                    kf1Var.n(r3);
                    i1cVar2.b((kf1Var.f(3) << 30) | (kf1Var.f(15) << 15) | kf1Var.f(15));
                    b69Var.f = r3;
                }
                j3 = i1cVar2.b(f);
            } else {
                j3 = j;
            }
            nx3Var2.g(4, j3);
            nx3Var2.b(z58Var2);
            nx3Var2.e();
            z58Var2.M(z58Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        byte[] bArr = new byte[14];
        md3 md3Var = (md3) na4Var;
        md3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            md3Var.a(bArr[13] & 7, false);
            md3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        i1c i1cVar = this.a;
        boolean z2 = true;
        if (i1cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = i1cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            i1cVar.g(j2);
        }
        ln4 ln4Var = this.i;
        if (ln4Var != null) {
            ln4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                b69 b69Var = (b69) sparseArray.valueAt(i);
                b69Var.f = false;
                b69Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.j = oa4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((b69) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
