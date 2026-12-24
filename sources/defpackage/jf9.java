package defpackage;

import android.util.SparseArray;
import java.util.List;
public final class jf9 implements tf4 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public zs4 i;
    public vf4 j;
    public boolean k;
    public final udc a = new udc(0);
    public final ye8 c = new ye8(4096);
    public final SparseArray b = new SparseArray();
    public final hf9 d = new hf9((byte) 0);

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        long j;
        ?? r3;
        ?? r2;
        long j2;
        long j3;
        long j4;
        e24 e24Var;
        hf9 hf9Var = this.d;
        udc udcVar = hf9Var.b;
        this.j.getClass();
        long j5 = ((xg3) uf4Var).c;
        int i = (j5 > (-1L) ? 1 : (j5 == (-1L) ? 0 : -1));
        long j6 = -9223372036854775807L;
        if (i != 0 && !hf9Var.d) {
            ye8 ye8Var = hf9Var.c;
            if (!hf9Var.f) {
                xg3 xg3Var = (xg3) uf4Var;
                long j7 = xg3Var.c;
                int min = (int) Math.min(20000L, j7);
                long j8 = j7 - min;
                if (xg3Var.d != j8) {
                    w41Var.a = j8;
                    return 1;
                }
                ye8Var.K(min);
                xg3Var.f = 0;
                xg3Var.h(ye8Var.a, 0, min, false);
                int i2 = ye8Var.b;
                int i3 = ye8Var.c - 4;
                while (true) {
                    if (i3 < i2) {
                        break;
                    }
                    if (hf9.b(i3, ye8Var.a) == 442) {
                        ye8Var.N(i3 + 4);
                        long c = hf9.c(ye8Var);
                        if (c != -9223372036854775807L) {
                            j6 = c;
                            break;
                        }
                    }
                    i3--;
                }
                hf9Var.h = j6;
                hf9Var.f = true;
                return 0;
            } else if (hf9Var.h == -9223372036854775807L) {
                hf9Var.a((xg3) uf4Var);
                return 0;
            } else if (!hf9Var.e) {
                xg3 xg3Var2 = (xg3) uf4Var;
                int min2 = (int) Math.min(20000L, xg3Var2.c);
                if (xg3Var2.d != 0) {
                    w41Var.a = 0L;
                    return 1;
                }
                ye8Var.K(min2);
                xg3Var2.f = 0;
                xg3Var2.h(ye8Var.a, 0, min2, false);
                int i4 = ye8Var.b;
                int i5 = ye8Var.c;
                while (true) {
                    if (i4 >= i5 - 3) {
                        break;
                    }
                    if (hf9.b(i4, ye8Var.a) == 442) {
                        ye8Var.N(i4 + 4);
                        long c2 = hf9.c(ye8Var);
                        if (c2 != -9223372036854775807L) {
                            j6 = c2;
                            break;
                        }
                    }
                    i4++;
                }
                hf9Var.g = j6;
                hf9Var.e = true;
                return 0;
            } else {
                long j9 = hf9Var.g;
                if (j9 == -9223372036854775807L) {
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                }
                hf9Var.i = udcVar.c(hf9Var.h) - udcVar.b(j9);
                hf9Var.a((xg3) uf4Var);
                return 0;
            }
        }
        if (!this.k) {
            this.k = true;
            long j10 = hf9Var.i;
            if (j10 != -9223372036854775807L) {
                r2 = 0;
                r3 = 1;
                j = 0;
                zs4 zs4Var = new zs4(new q6g((byte) 14), new aj4(udcVar), j10, 1 + j10, 0L, j5, 188L, 1000);
                this.i = zs4Var;
                this.j.A1(zs4Var.a);
            } else {
                r3 = 1;
                r2 = 0;
                j = 0;
                this.j.A1(new kf0(j10));
            }
        } else {
            j = 0;
            r3 = 1;
            r2 = 0;
        }
        zs4 zs4Var2 = this.i;
        if (zs4Var2 != null && zs4Var2.c != null) {
            return zs4Var2.a((xg3) uf4Var, w41Var);
        }
        xg3 xg3Var3 = (xg3) uf4Var;
        xg3Var3.f = r2;
        if (i != 0) {
            j2 = j5 - xg3Var3.m();
        } else {
            j2 = -1;
        }
        if (j2 != -1 && j2 < 4) {
            g();
            return -1;
        }
        ye8 ye8Var2 = this.c;
        if (!xg3Var3.h(ye8Var2.a, r2, 4, r3)) {
            g();
            return -1;
        }
        ye8Var2.N(r2);
        int m = ye8Var2.m();
        if (m == 441) {
            g();
            return -1;
        } else if (m == 442) {
            xg3Var3.h(ye8Var2.a, r2, 10, r2);
            ye8Var2.N(9);
            xg3Var3.i((ye8Var2.A() & 7) + 14, r2);
            return r2;
        } else if (m == 443) {
            xg3Var3.h(ye8Var2.a, r2, 2, r2);
            ye8Var2.N(r2);
            xg3Var3.i(ye8Var2.H() + 6, r2);
            return r2;
        } else if (((m & (-256)) >> 8) != r3) {
            xg3Var3.i(r3, r2);
            return r2;
        } else {
            int i6 = m & 255;
            SparseArray sparseArray = this.b;
            if9 if9Var = (if9) sparseArray.get(i6);
            if (!this.e) {
                if (if9Var == null) {
                    if (i6 == 189) {
                        e24Var = new g4("video/mp2p");
                        this.f = r3;
                        this.h = xg3Var3.d;
                    } else if ((m & 224) == 192) {
                        e24Var = new yv7(null, r2, "video/mp2p");
                        this.f = r3;
                        this.h = xg3Var3.d;
                    } else if ((m & 240) == 224) {
                        e24Var = new kq5(null, "video/mp2p");
                        this.g = r3;
                        this.h = xg3Var3.d;
                    } else {
                        e24Var = null;
                    }
                    if (e24Var != null) {
                        e24Var.g(this.j, new rrc(i6, 256));
                        if9Var = new if9(e24Var, this.a);
                        sparseArray.put(i6, if9Var);
                    }
                }
                if (this.f && this.g) {
                    j4 = this.h + 8192;
                } else {
                    j4 = 1048576;
                }
                if (xg3Var3.d > j4) {
                    this.e = r3;
                    this.j.a0();
                }
            }
            xg3Var3.h(ye8Var2.a, r2, 2, r2);
            ye8Var2.N(r2);
            int H = ye8Var2.H() + 6;
            if (if9Var == null) {
                xg3Var3.i(H, r2);
                return r2;
            }
            ye8Var2.K(H);
            xg3Var3.f(ye8Var2.a, r2, H, r2);
            ye8Var2.N(6);
            e24 e24Var2 = if9Var.a;
            dh1 dh1Var = if9Var.c;
            ye8Var2.k(r2, 3, dh1Var.b);
            dh1Var.l(r2);
            dh1Var.n(8);
            if9Var.d = dh1Var.e();
            if9Var.e = dh1Var.e();
            dh1Var.n(6);
            ye8Var2.k(r2, dh1Var.f(8), dh1Var.b);
            dh1Var.l(r2);
            udc udcVar2 = if9Var.b;
            if (if9Var.d) {
                dh1Var.n(4);
                dh1Var.n(r3);
                dh1Var.n(r3);
                long f = (dh1Var.f(3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15);
                dh1Var.n(r3);
                if (!if9Var.f && if9Var.e) {
                    dh1Var.n(4);
                    dh1Var.n(r3);
                    dh1Var.n(r3);
                    dh1Var.n(r3);
                    udcVar2.b((dh1Var.f(3) << 30) | (dh1Var.f(15) << 15) | dh1Var.f(15));
                    if9Var.f = r3;
                }
                j3 = udcVar2.b(f);
            } else {
                j3 = j;
            }
            e24Var2.f(4, j3);
            e24Var2.a(ye8Var2);
            e24Var2.d();
            ye8Var2.M(ye8Var2.a.length);
            return r2;
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        byte[] bArr = new byte[14];
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            xg3Var.a(bArr[13] & 7, false);
            xg3Var.h(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        udc udcVar = this.a;
        boolean z2 = true;
        if (udcVar.e() == -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            long d = udcVar.d();
            if (d == -9223372036854775807L || d == 0 || d == j2) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            udcVar.g(j2);
        }
        zs4 zs4Var = this.i;
        if (zs4Var != null) {
            zs4Var.d(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                if9 if9Var = (if9) sparseArray.valueAt(i);
                if9Var.f = false;
                if9Var.a.c();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.j = vf4Var;
    }

    public final void g() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i < sparseArray.size()) {
                ((if9) sparseArray.valueAt(i)).a.e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
