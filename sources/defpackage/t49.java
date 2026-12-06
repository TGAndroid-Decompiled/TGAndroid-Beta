package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class t49 implements ia4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public hn4 i;
    public ka4 j;
    public boolean k;
    public final o0c a = new o0c(0);
    public final r48 c = new r48(4096);
    public final SparseArray b = new SparseArray();
    public final r49 d = new r49((byte) 0);

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        jx3 jx3Var;
        r49 r49Var = this.d;
        o0c o0cVar = r49Var.b;
        this.j.getClass();
        long j5 = ((hd3) ja4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !r49Var.d) {
            r48 r48Var = r49Var.c;
            if (!r49Var.f) {
                hd3 hd3Var = (hd3) ja4Var;
                long j7 = hd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (hd3Var.d != j8) {
                    z21Var.a = j8;
                    return 1;
                }
                r48Var.K(min);
                hd3Var.f = 0;
                hd3Var.d(r48Var.a, 0, min, false);
                int i2 = r48Var.b;
                int i3 = r48Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (r49.b(i3, r48Var.a) == 442) {
                        r48Var.N(i3 + 4);
                        long c = r49.c(r48Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                r49Var.h = j6;
                r49Var.f = true;
                return 0;
            } else if (r49Var.h == -9223372036854775807L) {
                r49Var.a((hd3) ja4Var);
                return 0;
            } else if (!r49Var.e) {
                hd3 hd3Var2 = (hd3) ja4Var;
                int min2 = (int) Math.min(20000L, hd3Var2.c);
                if (hd3Var2.d != 0) {
                    z21Var.a = 0L;
                    return 1;
                }
                r48Var.K(min2);
                hd3Var2.f = 0;
                hd3Var2.d(r48Var.a, 0, min2, false);
                int i4 = r48Var.b;
                int i5 = r48Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (r49.b(i4, r48Var.a) == 442) {
                        r48Var.N(i4 + 4);
                        long c2 = r49.c(r48Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                r49Var.g = j6;
                r49Var.e = true;
                return 0;
            } else {
                long j9 = r49Var.g;
                if (j9 == -9223372036854775807L) {
                    r49Var.a((hd3) ja4Var);
                    return 0;
                }
                r49Var.i = o0cVar.c(r49Var.h) - o0cVar.b(j9);
                r49Var.a((hd3) ja4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = r49Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                hn4 hn4Var = new hn4(new Object(), new et4(o0cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = hn4Var;
                this.j.l0(hn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.l0(new td0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        hn4 hn4Var2 = this.i;
        if (hn4Var2 != null && hn4Var2.c != null) {
            return hn4Var2.a((hd3) ja4Var, z21Var);
        }
        hd3 hd3Var3 = (hd3) ja4Var;
        hd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - hd3Var3.f();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        r48 r48Var2 = this.c;
        if (!hd3Var3.d(r48Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        r48Var2.N(r2);
        int m = r48Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            hd3Var3.d(r48Var2.a, r2, 10, r2);
            r48Var2.N(9);
            hd3Var3.l((r48Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            hd3Var3.d(r48Var2.a, r2, 2, r2);
            r48Var2.N(r2);
            hd3Var3.l(r48Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            hd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            s49 s49Var = (s49) sparseArray.get(i6);
            if (!this.e) {
                if (s49Var == null) {
                    if (i6 == 189) {
                        jx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = hd3Var3.d;
                    } else if ((m & 224) == 192) {
                        jx3Var = new vm7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = hd3Var3.d;
                    } else if ((m & 240) == 224) {
                        jx3Var = new ii5(null, "video/mp2p");
                        this.g = r3;
                        this.h = hd3Var3.d;
                    } else {
                        jx3Var = null;
                    }
                    if (jx3Var != null) {
                        jx3Var.h(this.j, new eec(i6, 256));
                        s49Var = new s49(jx3Var, this.a);
                        sparseArray.put(i6, s49Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (hd3Var3.d > j4) {
                    this.e = r3;
                    this.j.B();
                }
            }
            hd3Var3.d(r48Var2.a, r2, 2, r2);
            r48Var2.N(r2);
            int H = r48Var2.H() + 6;
            if (s49Var == null) {
                hd3Var3.l(H, r2);
                return r2;
            }
            r48Var2.K(H);
            hd3Var3.c(r48Var2.a, r2, H, r2);
            r48Var2.N(6);
            jx3 jx3Var2 = s49Var.a;
            ef1 ef1Var = s49Var.c;
            r48Var2.k(r2, 3, ef1Var.b);
            ef1Var.l(r2);
            ef1Var.n(8);
            s49Var.d = ef1Var.e();
            s49Var.e = ef1Var.e();
            ef1Var.n(6);
            r48Var2.k(r2, ef1Var.f(8), ef1Var.b);
            ef1Var.l(r2);
            o0c o0cVar2 = s49Var.b;
            if (s49Var.d) {
                ef1Var.n(4);
                ef1Var.n(r3);
                ef1Var.n(r3);
                long f = (ef1Var.f(3) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15);
                ef1Var.n(r3);
                if (!s49Var.f && s49Var.e) {
                    ef1Var.n(4);
                    ef1Var.n(r3);
                    ef1Var.n(r3);
                    ef1Var.n(r3);
                    o0cVar2.b((ef1Var.f(3) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15));
                    s49Var.f = r3;
                }
                j3 = o0cVar2.b(f);
            } else {
                j3 = j;
            }
            jx3Var2.g(4, j3);
            jx3Var2.b(r48Var2);
            jx3Var2.e();
            r48Var2.M(r48Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        byte[] bArr = new byte[14];
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            hd3Var.a(bArr[13] & 7, false);
            hd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        o0c o0cVar = this.a;
        boolean z2 = true;
        if (o0cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = o0cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            o0cVar.g(j2);
        }
        hn4 hn4Var = this.i;
        if (hn4Var != null) {
            hn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                s49 s49Var = (s49) sparseArray.valueAt(i);
                s49Var.f = false;
                s49Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.j = ka4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((s49) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
