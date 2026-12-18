package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class rd9 implements pe4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public tr4 i;
    public re4 j;
    public boolean k;
    public final pbc a = new pbc(0);
    public final jd8 c = new jd8(4096);
    public final SparseArray b = new SparseArray();
    public final pd9 d = new pd9((byte) 0);

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        x04 x04Var;
        pd9 pd9Var = this.d;
        pbc pbcVar = pd9Var.b;
        this.j.getClass();
        long j5 = ((tf3) qe4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !pd9Var.d) {
            jd8 jd8Var = pd9Var.c;
            if (!pd9Var.f) {
                tf3 tf3Var = (tf3) qe4Var;
                long j7 = tf3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (tf3Var.d != j8) {
                    w31Var.a = j8;
                    return 1;
                }
                jd8Var.K(min);
                tf3Var.f = 0;
                tf3Var.l(jd8Var.a, 0, min, false);
                int i2 = jd8Var.b;
                int i3 = jd8Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (pd9.b(i3, jd8Var.a) == 442) {
                        jd8Var.N(i3 + 4);
                        long c = pd9.c(jd8Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                pd9Var.h = j6;
                pd9Var.f = true;
                return 0;
            } else if (pd9Var.h == -9223372036854775807L) {
                pd9Var.a((tf3) qe4Var);
                return 0;
            } else if (!pd9Var.e) {
                tf3 tf3Var2 = (tf3) qe4Var;
                int min2 = (int) Math.min(20000L, tf3Var2.c);
                if (tf3Var2.d != 0) {
                    w31Var.a = 0L;
                    return 1;
                }
                jd8Var.K(min2);
                tf3Var2.f = 0;
                tf3Var2.l(jd8Var.a, 0, min2, false);
                int i4 = jd8Var.b;
                int i5 = jd8Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (pd9.b(i4, jd8Var.a) == 442) {
                        jd8Var.N(i4 + 4);
                        long c2 = pd9.c(jd8Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                pd9Var.g = j6;
                pd9Var.e = true;
                return 0;
            } else {
                long j9 = pd9Var.g;
                if (j9 == -9223372036854775807L) {
                    pd9Var.a((tf3) qe4Var);
                    return 0;
                }
                pd9Var.i = pbcVar.c(pd9Var.h) - pbcVar.b(j9);
                pd9Var.a((tf3) qe4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = pd9Var.i;
            if (j10 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                tr4 tr4Var = new tr4(new e4g((byte) 14), new lu4(pbcVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = tr4Var;
                this.j.S1(tr4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.S1(new ke0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        tr4 tr4Var2 = this.i;
        if (tr4Var2 != null && tr4Var2.c != null) {
            return tr4Var2.a((tf3) qe4Var, w31Var);
        }
        tf3 tf3Var3 = (tf3) qe4Var;
        tf3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - tf3Var3.m();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        jd8 jd8Var2 = this.c;
        if (!tf3Var3.l(jd8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        jd8Var2.N(r2);
        int m = jd8Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            tf3Var3.l(jd8Var2.a, r2, 10, r2);
            jd8Var2.N(9);
            tf3Var3.h((jd8Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            tf3Var3.l(jd8Var2.a, r2, 2, r2);
            jd8Var2.N(r2);
            tf3Var3.h(jd8Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            tf3Var3.h(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            qd9 qd9Var = (qd9) sparseArray.get(i6);
            if (!this.e) {
                if (qd9Var == null) {
                    if (i6 == 189) {
                        x04Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = tf3Var3.d;
                    } else if ((m & 224) == 192) {
                        x04Var = new mu7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = tf3Var3.d;
                    } else if ((m & 240) == 224) {
                        x04Var = new dp5(null, "video/mp2p");
                        this.g = r3;
                        this.h = tf3Var3.d;
                    } else {
                        x04Var = null;
                    }
                    if (x04Var != null) {
                        x04Var.h(this.j, new mpc(i6, 256));
                        qd9Var = new qd9(x04Var, this.a);
                        sparseArray.put(i6, qd9Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (tf3Var3.d > j4) {
                    this.e = r3;
                    this.j.E0();
                }
            }
            tf3Var3.l(jd8Var2.a, r2, 2, r2);
            jd8Var2.N(r2);
            int H = jd8Var2.H() + 6;
            if (qd9Var == null) {
                tf3Var3.h(H, r2);
                return r2;
            }
            jd8Var2.K(H);
            tf3Var3.f(jd8Var2.a, r2, H, r2);
            jd8Var2.N(6);
            x04 x04Var2 = qd9Var.a;
            eg1 eg1Var = qd9Var.c;
            jd8Var2.k(r2, 3, eg1Var.b);
            eg1Var.l(r2);
            eg1Var.n(8);
            qd9Var.d = eg1Var.e();
            qd9Var.e = eg1Var.e();
            eg1Var.n(6);
            jd8Var2.k(r2, eg1Var.f(8), eg1Var.b);
            eg1Var.l(r2);
            pbc pbcVar2 = qd9Var.b;
            if (qd9Var.d) {
                eg1Var.n(4);
                eg1Var.n(r3);
                eg1Var.n(r3);
                long f = (eg1Var.f(3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15);
                eg1Var.n(r3);
                if (!qd9Var.f && qd9Var.e) {
                    eg1Var.n(4);
                    eg1Var.n(r3);
                    eg1Var.n(r3);
                    eg1Var.n(r3);
                    pbcVar2.b((eg1Var.f(3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15));
                    qd9Var.f = r3;
                }
                j3 = pbcVar2.b(f);
            } else {
                j3 = j;
            }
            x04Var2.g(4, j3);
            x04Var2.b(jd8Var2);
            x04Var2.e();
            jd8Var2.M(jd8Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        byte[] bArr = new byte[14];
        tf3 tf3Var = (tf3) qe4Var;
        tf3Var.l(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            tf3Var.a(bArr[13] & 7, false);
            tf3Var.l(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        pbc pbcVar = this.a;
        boolean z2 = true;
        if (pbcVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = pbcVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            pbcVar.g(j2);
        }
        tr4 tr4Var = this.i;
        if (tr4Var != null) {
            tr4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                qd9 qd9Var = (qd9) sparseArray.valueAt(i);
                qd9Var.f = false;
                qd9Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.j = re4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((qd9) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
