package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class s59 implements la4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public kn4 i;
    public na4 j;
    public boolean k;
    public final d1c a = new d1c(0);
    public final o58 c = new o58(4096);
    public final SparseArray b = new SparseArray();
    public final q59 d = new q59((byte) 0);

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        lx3 lx3Var;
        q59 q59Var = this.d;
        d1c d1cVar = q59Var.b;
        this.j.getClass();
        long j5 = ((kd3) ma4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !q59Var.d) {
            o58 o58Var = q59Var.c;
            if (!q59Var.f) {
                kd3 kd3Var = (kd3) ma4Var;
                long j7 = kd3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (kd3Var.d != j8) {
                    e31Var.a = j8;
                    return 1;
                }
                o58Var.K(min);
                kd3Var.f = 0;
                kd3Var.d(o58Var.a, 0, min, false);
                int i2 = o58Var.b;
                int i3 = o58Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (q59.b(i3, o58Var.a) == 442) {
                        o58Var.N(i3 + 4);
                        long c = q59.c(o58Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                q59Var.h = j6;
                q59Var.f = true;
                return 0;
            } else if (q59Var.h == -9223372036854775807L) {
                q59Var.a((kd3) ma4Var);
                return 0;
            } else if (!q59Var.e) {
                kd3 kd3Var2 = (kd3) ma4Var;
                int min2 = (int) Math.min(20000L, kd3Var2.c);
                if (kd3Var2.d != 0) {
                    e31Var.a = 0L;
                    return 1;
                }
                o58Var.K(min2);
                kd3Var2.f = 0;
                kd3Var2.d(o58Var.a, 0, min2, false);
                int i4 = o58Var.b;
                int i5 = o58Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (q59.b(i4, o58Var.a) == 442) {
                        o58Var.N(i4 + 4);
                        long c2 = q59.c(o58Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                q59Var.g = j6;
                q59Var.e = true;
                return 0;
            } else {
                long j9 = q59Var.g;
                if (j9 == -9223372036854775807L) {
                    q59Var.a((kd3) ma4Var);
                    return 0;
                }
                q59Var.i = d1cVar.c(q59Var.h) - d1cVar.b(j9);
                q59Var.a((kd3) ma4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = q59Var.i;
            if (j10 != -9223372036854775807L) {
                j = 0;
                r3 = 1;
                r2 = 0;
                kn4 kn4Var = new kn4(new Object(), new it4(d1cVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = kn4Var;
                this.j.Q0(kn4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.Q0(new yd0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        kn4 kn4Var2 = this.i;
        if (kn4Var2 != null && kn4Var2.c != null) {
            return kn4Var2.a((kd3) ma4Var, e31Var);
        }
        kd3 kd3Var3 = (kd3) ma4Var;
        kd3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - kd3Var3.f();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        o58 o58Var2 = this.c;
        if (!kd3Var3.d(o58Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        o58Var2.N(r2);
        int m = o58Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            kd3Var3.d(o58Var2.a, r2, 10, r2);
            o58Var2.N(9);
            kd3Var3.l((o58Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            kd3Var3.d(o58Var2.a, r2, 2, r2);
            o58Var2.N(r2);
            kd3Var3.l(o58Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            kd3Var3.l(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            r59 r59Var = (r59) sparseArray.get(i6);
            if (!this.e) {
                if (r59Var == null) {
                    if (i6 == 189) {
                        lx3Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = kd3Var3.d;
                    } else if ((m & 224) == 192) {
                        lx3Var = new on7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = kd3Var3.d;
                    } else if ((m & 240) == 224) {
                        lx3Var = new lj5(null, "video/mp2p");
                        this.g = r3;
                        this.h = kd3Var3.d;
                    } else {
                        lx3Var = null;
                    }
                    if (lx3Var != null) {
                        lx3Var.h(this.j, new tec(i6, 256));
                        r59Var = new r59(lx3Var, this.a);
                        sparseArray.put(i6, r59Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (kd3Var3.d > j4) {
                    this.e = r3;
                    this.j.B();
                }
            }
            kd3Var3.d(o58Var2.a, r2, 2, r2);
            o58Var2.N(r2);
            int H = o58Var2.H() + 6;
            if (r59Var == null) {
                kd3Var3.l(H, r2);
                return r2;
            }
            o58Var2.K(H);
            kd3Var3.c(o58Var2.a, r2, H, r2);
            o58Var2.N(6);
            lx3 lx3Var2 = r59Var.a;
            jf1 jf1Var = r59Var.c;
            o58Var2.k(r2, 3, jf1Var.b);
            jf1Var.l(r2);
            jf1Var.n(8);
            r59Var.d = jf1Var.e();
            r59Var.e = jf1Var.e();
            jf1Var.n(6);
            o58Var2.k(r2, jf1Var.f(8), jf1Var.b);
            jf1Var.l(r2);
            d1c d1cVar2 = r59Var.b;
            if (r59Var.d) {
                jf1Var.n(4);
                jf1Var.n(r3);
                jf1Var.n(r3);
                long f = (jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15);
                jf1Var.n(r3);
                if (!r59Var.f && r59Var.e) {
                    jf1Var.n(4);
                    jf1Var.n(r3);
                    jf1Var.n(r3);
                    jf1Var.n(r3);
                    d1cVar2.b((jf1Var.f(3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15));
                    r59Var.f = r3;
                }
                j3 = d1cVar2.b(f);
            } else {
                j3 = j;
            }
            lx3Var2.g(4, j3);
            lx3Var2.b(o58Var2);
            lx3Var2.e();
            o58Var2.M(o58Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        byte[] bArr = new byte[14];
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            kd3Var.a(bArr[13] & 7, false);
            kd3Var.d(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        d1c d1cVar = this.a;
        boolean z2 = true;
        if (d1cVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = d1cVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d1cVar.g(j2);
        }
        kn4 kn4Var = this.i;
        if (kn4Var != null) {
            kn4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                r59 r59Var = (r59) sparseArray.valueAt(i);
                r59Var.f = false;
                r59Var.a.d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.j = na4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((r59) sparseArray.valueAt(i)).a.f();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
