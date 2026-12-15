package defpackage;

import java.util.Arrays;
import java.util.Collections;
public final class pb implements cy3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public hcc h;
    public hcc i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public hcc v;
    public long w;
    public final nf1 b = new nf1(7, new byte[7]);
    public final v68 c = new v68(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public pb(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    @Override
    public final void b(v68 v68Var) {
        int i;
        int i2;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i3;
        boolean z;
        int i4;
        this.h.getClass();
        String str = smc.a;
        while (v68Var.a() > 0) {
            byte b4 = this.j;
            v68 v68Var2 = this.c;
            byte b5 = 3;
            nf1 nf1Var = this.b;
            int i5 = 0;
            int i6 = 4;
            boolean z2 = true;
            int i7 = 1;
            if (b4 != 0) {
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 == 4) {
                                int min = Math.min(v68Var.a(), this.t - this.k);
                                this.v.e(min, v68Var);
                                int i8 = this.k + min;
                                this.k = i8;
                                if (i8 == this.t) {
                                    if (this.u == -9223372036854775807L) {
                                        z2 = false;
                                    }
                                    o7f.p(z2);
                                    this.v.a(this.u, 1, this.t, 0, null);
                                    this.u += this.w;
                                    this.j = (byte) 0;
                                    this.k = 0;
                                    this.l = (short) 256;
                                }
                            } else {
                                vrb.a();
                                return;
                            }
                        } else {
                            if (this.m) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            byte[] bArr = nf1Var.b;
                            int min2 = Math.min(v68Var.a(), i - this.k);
                            v68Var.k(this.k, min2, bArr);
                            int i9 = this.k + min2;
                            this.k = i9;
                            if (i9 == i) {
                                nf1Var.l(0);
                                if (!this.r) {
                                    int f = nf1Var.f(2) + 1;
                                    if (f != 2) {
                                        nqd.f("AdtsReader", "Detected audio object type: " + f + ", but assuming AAC LC.");
                                        f = 2;
                                    }
                                    nf1Var.n(5);
                                    int f2 = nf1Var.f(3);
                                    int i10 = this.p;
                                    byte[] bArr2 = {(byte) (((f << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((f2 << 3) & 120))};
                                    h1 j = up2.j(new nf1(2, bArr2), false);
                                    hs4 hs4Var = new hs4();
                                    hs4Var.a = this.g;
                                    hs4Var.r = wm7.n(this.f);
                                    hs4Var.s = wm7.n("audio/mp4a-latm");
                                    hs4Var.k = j.c;
                                    hs4Var.M = j.b;
                                    hs4Var.O = j.a;
                                    hs4Var.v = Collections.singletonList(bArr2);
                                    hs4Var.d = this.d;
                                    hs4Var.f = this.e;
                                    is4 is4Var = new is4(hs4Var);
                                    this.s = 1024000000 / is4Var.P;
                                    this.h.g(is4Var);
                                    this.r = true;
                                } else {
                                    nf1Var.n(10);
                                }
                                nf1Var.n(4);
                                int f3 = nf1Var.f(13);
                                int i11 = f3 - 7;
                                if (this.m) {
                                    i11 = f3 - 9;
                                }
                                hcc hccVar = this.h;
                                long j2 = this.s;
                                this.j = (byte) 4;
                                this.k = 0;
                                this.v = hccVar;
                                this.w = j2;
                                this.t = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = v68Var2.a;
                        int min3 = Math.min(v68Var.a(), 10 - this.k);
                        v68Var.k(this.k, min3, bArr3);
                        int i12 = this.k + min3;
                        this.k = i12;
                        if (i12 == 10) {
                            this.i.e(10, v68Var2);
                            v68Var2.N(6);
                            hcc hccVar2 = this.i;
                            this.j = (byte) 4;
                            this.k = 10;
                            this.v = hccVar2;
                            this.w = 0L;
                            this.t = v68Var2.z() + 10;
                        }
                    }
                } else if (v68Var.a() != 0) {
                    nf1Var.b[0] = v68Var.a[v68Var.b];
                    nf1Var.l(2);
                    int f4 = nf1Var.f(4);
                    int i13 = this.p;
                    if (i13 != -1 && f4 != i13) {
                        this.n = false;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    } else {
                        if (!this.n) {
                            this.n = true;
                            this.o = this.q;
                            this.p = f4;
                        }
                        this.j = (byte) 3;
                        this.k = 0;
                    }
                }
            } else {
                byte[] bArr4 = v68Var.a;
                int i14 = v68Var.b;
                int i15 = v68Var.c;
                while (true) {
                    if (i14 < i15) {
                        i2 = i14 + 1;
                        b = b5;
                        b2 = bArr4[i14];
                        int i16 = b2 & 255;
                        if (this.l == 512 && (((65280 | ((((byte) i16) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520) {
                            if (this.n) {
                                break;
                            }
                            int i17 = i14 - 1;
                            v68Var.N(i14);
                            byte[] bArr5 = nf1Var.b;
                            if (v68Var.a() >= i7) {
                                v68Var.k(i5, i7, bArr5);
                                nf1Var.l(i6);
                                int f5 = nf1Var.f(i7);
                                int i18 = this.o;
                                if (i18 == -1 || f5 == i18) {
                                    if (this.p != -1) {
                                        byte[] bArr6 = nf1Var.b;
                                        if (v68Var.a() < i7) {
                                            break;
                                        }
                                        v68Var.k(i5, i7, bArr6);
                                        nf1Var.l(2);
                                        i4 = 4;
                                        if (nf1Var.f(4) == this.p) {
                                            v68Var.N(i2);
                                        }
                                    } else {
                                        i4 = 4;
                                    }
                                    byte[] bArr7 = nf1Var.b;
                                    if (v68Var.a() < i4) {
                                        break;
                                    }
                                    v68Var.k(i5, i4, bArr7);
                                    nf1Var.l(14);
                                    int f6 = nf1Var.f(13);
                                    if (f6 >= 7) {
                                        byte[] bArr8 = v68Var.a;
                                        int i19 = v68Var.c;
                                        int i20 = i17 + f6;
                                        if (i20 < i19) {
                                            byte b6 = bArr8[i20];
                                            if (b6 == -1) {
                                                int i21 = i20 + 1;
                                                if (i21 == i19) {
                                                    break;
                                                }
                                                byte b7 = bArr8[i21];
                                                if ((((65280 | ((b7 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b7 & 8) >> 3) == f5) {
                                                    break;
                                                }
                                            } else if (b6 == 73) {
                                                int i22 = i20 + 1;
                                                if (i22 == i19) {
                                                    break;
                                                } else if (bArr8[i22] == 68) {
                                                    int i23 = i20 + 2;
                                                    if (i23 == i19) {
                                                        break;
                                                    } else if (bArr8[i23] == 51) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                            r4 = true;
                        } else {
                            r4 = i7;
                        }
                        short s = this.l;
                        int i24 = i16 | s;
                        if (i24 != 329) {
                            if (i24 != 511) {
                                if (i24 != 836) {
                                    if (i24 != 1075) {
                                        if (s != 256) {
                                            this.l = (short) 256;
                                            b3 = 3;
                                            i3 = 0;
                                            i7 = r4;
                                            i6 = 4;
                                            i5 = i3;
                                            b5 = b3;
                                        } else {
                                            b3 = 3;
                                            i3 = 0;
                                        }
                                    } else {
                                        this.j = (byte) 2;
                                        this.k = 3;
                                        this.t = 0;
                                        v68Var2.N(0);
                                        v68Var.N(i2);
                                        break;
                                    }
                                } else {
                                    b3 = 3;
                                    i3 = 0;
                                    this.l = (short) 1024;
                                }
                            } else {
                                b3 = 3;
                                i3 = 0;
                                this.l = (short) 512;
                            }
                        } else {
                            b3 = 3;
                            i3 = 0;
                            this.l = (short) 768;
                        }
                        i14 = i2;
                        i7 = r4;
                        i6 = 4;
                        i5 = i3;
                        b5 = b3;
                    } else {
                        v68Var.N(i14);
                        break;
                    }
                }
                this.q = (b2 & 8) >> 3;
                if ((b2 & 1) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.m = z;
                if (!this.n) {
                    this.j = (byte) 1;
                    this.k = 0;
                } else {
                    this.j = b;
                    this.k = 0;
                }
                v68Var.N(i2);
            }
        }
    }

    @Override
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override
    public final void g(int i, long j) {
        this.u = j;
    }

    @Override
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.g = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 1);
        this.h = m0;
        this.v = m0;
        if (this.a) {
            xgcVar.a();
            xgcVar.b();
            hcc m02 = eb4Var.m0(xgcVar.d, 5);
            this.i = m02;
            hs4 hs4Var = new hs4();
            xgcVar.b();
            hs4Var.a = xgcVar.e;
            hs4Var.r = wm7.n(this.f);
            hs4Var.s = wm7.n("application/id3");
            n4c.v(hs4Var, m02);
            return;
        }
        this.i = new pr3();
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
