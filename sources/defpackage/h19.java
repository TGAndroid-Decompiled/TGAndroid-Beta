package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class h19 implements p84 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public el4 i;
    public r84 j;
    public boolean k;
    public final rwb a = new rwb(0);
    public final i18 c = new i18(4096);
    public final SparseArray b = new SparseArray();
    public final f19 d = new f19((byte) 0);

    @Override
    public final int b(q84 q84Var, w11 w11Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        mv3 mv3Var;
        f19 f19Var = this.d;
        rwb rwbVar = f19Var.b;
        this.j.getClass();
        long j5 = ((ob3) q84Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !f19Var.d) {
            i18 i18Var = f19Var.c;
            if (!f19Var.f) {
                ob3 ob3Var = (ob3) q84Var;
                long j7 = ob3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (ob3Var.d != j8) {
                    w11Var.a = j8;
                    return 1;
                }
                i18Var.K(min);
                ob3Var.f = 0;
                ob3Var.d(i18Var.a, 0, min, false);
                int i2 = i18Var.b;
                int i3 = i18Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (f19.b(i3, i18Var.a) == 442) {
                        i18Var.N(i3 + 4);
                        long c = f19.c(i18Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                f19Var.h = j6;
                f19Var.f = true;
                return 0;
            } else if (f19Var.h == -9223372036854775807L) {
                f19Var.a((ob3) q84Var);
                return 0;
            } else if (!f19Var.e) {
                ob3 ob3Var2 = (ob3) q84Var;
                int min2 = (int) Math.min(20000L, ob3Var2.c);
                if (ob3Var2.d != 0) {
                    w11Var.a = 0L;
                    return 1;
                }
                i18Var.K(min2);
                ob3Var2.f = 0;
                ob3Var2.d(i18Var.a, 0, min2, false);
                int i4 = i18Var.b;
                int i5 = i18Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (f19.b(i4, i18Var.a) == 442) {
                        i18Var.N(i4 + 4);
                        long c2 = f19.c(i18Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                f19Var.g = j6;
                f19Var.e = true;
                return 0;
            } else {
                long j9 = f19Var.g;
                if (j9 == -9223372036854775807L) {
                    f19Var.a((ob3) q84Var);
                    return 0;
                }
                f19Var.i = rwbVar.c(f19Var.h) - rwbVar.b(j9);
                f19Var.a((ob3) q84Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = f19Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                el4 el4Var = new el4(new Object(), new ao4(rwbVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = el4Var;
                this.j.m0(el4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.m0(new qc0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        el4 el4Var2 = this.i;
        if (el4Var2 != null && el4Var2.c != null) {
            return el4Var2.a((ob3) q84Var, w11Var);
        }
        ob3 ob3Var3 = (ob3) q84Var;
        ob3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - ob3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        i18 i18Var2 = this.c;
        if (!ob3Var3.d(i18Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        i18Var2.N(r2);
        int m = i18Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            ob3Var3.d(i18Var2.a, r2, 10, r2);
            i18Var2.N(9);
            ob3Var3.m((i18Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            ob3Var3.d(i18Var2.a, r2, 2, r2);
            i18Var2.N(r2);
            ob3Var3.m(i18Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            ob3Var3.m(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            g19 g19Var = (g19) sparseArray.get(i6);
            if (!this.e) {
                if (g19Var == null) {
                    if (i6 == 189) {
                        mv3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = ob3Var3.d;
                    } else if ((m & 224) == 192) {
                        mv3Var = new nk7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = ob3Var3.d;
                    } else if ((m & 240) == 224) {
                        mv3Var = new bg5(null, "video/mp2p");
                        this.g = r3;
                        this.h = ob3Var3.d;
                    } else {
                        mv3Var = null;
                    }
                    if (mv3Var != null) {
                        mv3Var.h(this.j, new iac(i6, 256));
                        g19Var = new g19(mv3Var, this.a);
                        sparseArray.put(i6, g19Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (ob3Var3.d > j4) {
                    this.e = r3;
                    this.j.C();
                }
            }
            ob3Var3.d(i18Var2.a, r2, 2, r2);
            i18Var2.N(r2);
            int H = i18Var2.H() + 6;
            if (g19Var == null) {
                ob3Var3.m(H, r2);
                return r2;
            }
            i18Var2.K(H);
            ob3Var3.c(i18Var2.a, r2, H, r2);
            i18Var2.N(6);
            mv3 mv3Var2 = g19Var.a;
            ae1 ae1Var = g19Var.c;
            i18Var2.k(r2, 3, ae1Var.b);
            ae1Var.l(r2);
            ae1Var.n(8);
            g19Var.d = ae1Var.e();
            g19Var.e = ae1Var.e();
            ae1Var.n(6);
            i18Var2.k(r2, ae1Var.f(8), ae1Var.b);
            ae1Var.l(r2);
            rwb rwbVar2 = g19Var.b;
            if (g19Var.d) {
                ae1Var.n(4);
                ae1Var.n(r3);
                ae1Var.n(r3);
                long f = (ae1Var.f(3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15);
                ae1Var.n(r3);
                if (!g19Var.f && g19Var.e) {
                    ae1Var.n(4);
                    ae1Var.n(r3);
                    ae1Var.n(r3);
                    ae1Var.n(r3);
                    rwbVar2.b((ae1Var.f(3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15));
                    g19Var.f = r3;
                }
                j3 = rwbVar2.b(f);
            } else {
                j3 = j;
            }
            mv3Var2.g(4, j3);
            mv3Var2.b(i18Var2);
            mv3Var2.e();
            i18Var2.M(i18Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(q84 q84Var) {
        byte[] bArr = new byte[14];
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            ob3Var.a(bArr[13] & 7, false);
            ob3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        rwb rwbVar = this.a;
        boolean z2 = true;
        if (rwbVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = rwbVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            rwbVar.g(j2);
        }
        el4 el4Var = this.i;
        if (el4Var != null) {
            el4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                g19 g19Var = (g19) sparseArray.valueAt(i);
                g19Var.f = false;
                g19Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.j = r84Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((g19) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
