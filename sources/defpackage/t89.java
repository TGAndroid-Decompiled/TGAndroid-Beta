package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class t89 implements za4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public yn4 i;
    public bb4 j;
    public boolean k;
    public final w5c a = new w5c(0);
    public final m88 c = new m88(4096);
    public final SparseArray b = new SparseArray();
    public final r89 d = new r89((byte) 0);

    @Override
    public final int b(ab4 ab4Var, b31 b31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        dy3 dy3Var;
        r89 r89Var = this.d;
        w5c w5cVar = r89Var.b;
        this.j.getClass();
        long j5 = ((sd3) ab4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !r89Var.d) {
            m88 m88Var = r89Var.c;
            if (!r89Var.f) {
                sd3 sd3Var = (sd3) ab4Var;
                long j7 = sd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (sd3Var.d != j8) {
                    b31Var.a = j8;
                    return 1;
                }
                m88Var.K(min);
                sd3Var.f = 0;
                sd3Var.d(m88Var.a, 0, min, false);
                int i2 = m88Var.b;
                int i3 = m88Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (r89.b(i3, m88Var.a) == 442) {
                        m88Var.N(i3 + 4);
                        long c = r89.c(m88Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                r89Var.h = j6;
                r89Var.f = true;
                return 0;
            } else if (r89Var.h == -9223372036854775807L) {
                r89Var.a((sd3) ab4Var);
                return 0;
            } else if (!r89Var.e) {
                sd3 sd3Var2 = (sd3) ab4Var;
                int min2 = (int) Math.min(20000L, sd3Var2.c);
                if (sd3Var2.d != 0) {
                    b31Var.a = 0L;
                    return 1;
                }
                m88Var.K(min2);
                sd3Var2.f = 0;
                sd3Var2.d(m88Var.a, 0, min2, false);
                int i4 = m88Var.b;
                int i5 = m88Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (r89.b(i4, m88Var.a) == 442) {
                        m88Var.N(i4 + 4);
                        long c2 = r89.c(m88Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                r89Var.g = j6;
                r89Var.e = true;
                return 0;
            } else {
                long j9 = r89Var.g;
                if (j9 == -9223372036854775807L) {
                    r89Var.a((sd3) ab4Var);
                    return 0;
                }
                r89Var.i = w5cVar.c(r89Var.h) - w5cVar.b(j9);
                r89Var.a((sd3) ab4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = r89Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                yn4 yn4Var = new yn4(new Object(), new fn4(w5cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = yn4Var;
                this.j.u0(yn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.u0(new zd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        yn4 yn4Var2 = this.i;
        if (yn4Var2 != null && yn4Var2.c != null) {
            return yn4Var2.a((sd3) ab4Var, b31Var);
        }
        sd3 sd3Var3 = (sd3) ab4Var;
        sd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - sd3Var3.e();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        m88 m88Var2 = this.c;
        if (!sd3Var3.d(m88Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        m88Var2.N(r2);
        int m = m88Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            sd3Var3.d(m88Var2.a, r2, 10, r2);
            m88Var2.N(9);
            sd3Var3.m((m88Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            sd3Var3.d(m88Var2.a, r2, 2, r2);
            m88Var2.N(r2);
            sd3Var3.m(m88Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            sd3Var3.m(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            s89 s89Var = (s89) sparseArray.get(i6);
            if (!this.e) {
                if (s89Var == null) {
                    if (i6 == 189) {
                        dy3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = sd3Var3.d;
                    } else if ((m & 224) == 192) {
                        dy3Var = new tp7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = sd3Var3.d;
                    } else if ((m & 240) == 224) {
                        dy3Var = new wk5(null, "video/mp2p");
                        this.g = r3;
                        this.h = sd3Var3.d;
                    } else {
                        dy3Var = null;
                    }
                    if (dy3Var != null) {
                        dy3Var.h(this.j, new ljc(i6, 256));
                        s89Var = new s89(dy3Var, this.a);
                        sparseArray.put(i6, s89Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (sd3Var3.d > j4) {
                    this.e = r3;
                    this.j.j0();
                }
            }
            sd3Var3.d(m88Var2.a, r2, 2, r2);
            m88Var2.N(r2);
            int H = m88Var2.H() + 6;
            if (s89Var == null) {
                sd3Var3.m(H, r2);
                return r2;
            }
            m88Var2.K(H);
            sd3Var3.c(m88Var2.a, r2, H, r2);
            m88Var2.N(6);
            dy3 dy3Var2 = s89Var.a;
            jf1 jf1Var = s89Var.c;
            m88Var2.k(r2, 3, jf1Var.b);
            jf1Var.l(r2);
            jf1Var.n(8);
            s89Var.d = jf1Var.e();
            s89Var.e = jf1Var.e();
            jf1Var.n(6);
            m88Var2.k(r2, jf1Var.f(8), jf1Var.b);
            jf1Var.l(r2);
            w5c w5cVar2 = s89Var.b;
            if (s89Var.d) {
                jf1Var.n(4);
                jf1Var.n(r3);
                jf1Var.n(r3);
                long f = (jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15);
                jf1Var.n(r3);
                if (!s89Var.f && s89Var.e) {
                    jf1Var.n(4);
                    jf1Var.n(r3);
                    jf1Var.n(r3);
                    jf1Var.n(r3);
                    w5cVar2.b((jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15));
                    s89Var.f = r3;
                }
                j3 = w5cVar2.b(f);
            } else {
                j3 = j;
            }
            dy3Var2.g(4, j3);
            dy3Var2.b(m88Var2);
            dy3Var2.e();
            m88Var2.M(m88Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        byte[] bArr = new byte[14];
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            sd3Var.a(bArr[13] & 7, false);
            sd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        w5c w5cVar = this.a;
        boolean z2 = true;
        if (w5cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = w5cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            w5cVar.g(j2);
        }
        yn4 yn4Var = this.i;
        if (yn4Var != null) {
            yn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                s89 s89Var = (s89) sparseArray.valueAt(i);
                s89Var.f = false;
                s89Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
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
                ((s89) sparseArray.valueAt(i)).a.f();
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
