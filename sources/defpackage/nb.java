package defpackage;

import java.util.Arrays;
import java.util.Collections;
public final class nb implements yy3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public axe h;
    public axe i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public axe v;
    public long w;
    public final of1 b = new of1(7, new byte[7]);
    public final z68 c = new z68(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public nb(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    @Override
    public final void e(z68 z68Var) {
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
        String str = t7f.a;
        while (z68Var.a() > 0) {
            byte b4 = this.j;
            z68 z68Var2 = this.c;
            byte b5 = 3;
            of1 of1Var = this.b;
            int i5 = 0;
            int i6 = 4;
            boolean z2 = true;
            int i7 = 1;
            if (b4 != 0) {
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 == 4) {
                                int min = Math.min(z68Var.a(), this.t - this.k);
                                this.v.e(min, z68Var);
                                int i8 = this.k + min;
                                this.k = i8;
                                if (i8 == this.t) {
                                    if (this.u == -9223372036854775807L) {
                                        z2 = false;
                                    }
                                    evh.q(z2);
                                    this.v.a(this.u, 1, this.t, 0, null);
                                    this.u += this.w;
                                    this.j = (byte) 0;
                                    this.k = 0;
                                    this.l = (short) 256;
                                }
                            } else {
                                vce.a();
                                return;
                            }
                        } else {
                            if (this.m) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            byte[] bArr = of1Var.b;
                            int min2 = Math.min(z68Var.a(), i - this.k);
                            z68Var.k(this.k, min2, bArr);
                            int i9 = this.k + min2;
                            this.k = i9;
                            if (i9 == i) {
                                of1Var.l(0);
                                if (!this.r) {
                                    int f = of1Var.f(2) + 1;
                                    if (f != 2) {
                                        cdg.g("AdtsReader", "Detected audio object type: " + f + ", but assuming AAC LC.");
                                        f = 2;
                                    }
                                    of1Var.n(5);
                                    int f2 = of1Var.f(3);
                                    int i10 = this.p;
                                    byte[] bArr2 = {(byte) (((f << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((f2 << 3) & 120))};
                                    g1 j = ep2.j(new of1(2, bArr2), false);
                                    ct4 ct4Var = new ct4();
                                    ct4Var.a = this.g;
                                    ct4Var.r = sm7.n(this.f);
                                    ct4Var.s = sm7.n("audio/mp4a-latm");
                                    ct4Var.k = j.c;
                                    ct4Var.M = j.b;
                                    ct4Var.O = j.a;
                                    ct4Var.v = Collections.singletonList(bArr2);
                                    ct4Var.d = this.d;
                                    ct4Var.f = this.e;
                                    dt4 dt4Var = new dt4(ct4Var);
                                    this.s = 1024000000 / dt4Var.P;
                                    this.h.g(dt4Var);
                                    this.r = true;
                                } else {
                                    of1Var.n(10);
                                }
                                of1Var.n(4);
                                int f3 = of1Var.f(13);
                                int i11 = f3 - 7;
                                if (this.m) {
                                    i11 = f3 - 9;
                                }
                                axe axeVar = this.h;
                                long j2 = this.s;
                                this.j = (byte) 4;
                                this.k = 0;
                                this.v = axeVar;
                                this.w = j2;
                                this.t = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = z68Var2.a;
                        int min3 = Math.min(z68Var.a(), 10 - this.k);
                        z68Var.k(this.k, min3, bArr3);
                        int i12 = this.k + min3;
                        this.k = i12;
                        if (i12 == 10) {
                            this.i.e(10, z68Var2);
                            z68Var2.N(6);
                            axe axeVar2 = this.i;
                            this.j = (byte) 4;
                            this.k = 10;
                            this.v = axeVar2;
                            this.w = 0L;
                            this.t = z68Var2.z() + 10;
                        }
                    }
                } else if (z68Var.a() != 0) {
                    of1Var.b[0] = z68Var.a[z68Var.b];
                    of1Var.l(2);
                    int f4 = of1Var.f(4);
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
                byte[] bArr4 = z68Var.a;
                int i14 = z68Var.b;
                int i15 = z68Var.c;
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
                            z68Var.N(i14);
                            byte[] bArr5 = of1Var.b;
                            if (z68Var.a() >= i7) {
                                z68Var.k(i5, i7, bArr5);
                                of1Var.l(i6);
                                int f5 = of1Var.f(i7);
                                int i18 = this.o;
                                if (i18 == -1 || f5 == i18) {
                                    if (this.p != -1) {
                                        byte[] bArr6 = of1Var.b;
                                        if (z68Var.a() < i7) {
                                            break;
                                        }
                                        z68Var.k(i5, i7, bArr6);
                                        of1Var.l(2);
                                        i4 = 4;
                                        if (of1Var.f(4) == this.p) {
                                            z68Var.N(i2);
                                        }
                                    } else {
                                        i4 = 4;
                                    }
                                    byte[] bArr7 = of1Var.b;
                                    if (z68Var.a() < i4) {
                                        break;
                                    }
                                    z68Var.k(i5, i4, bArr7);
                                    of1Var.l(14);
                                    int f6 = of1Var.f(13);
                                    if (f6 >= 7) {
                                        byte[] bArr8 = z68Var.a;
                                        int i19 = z68Var.c;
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
                                        z68Var2.N(0);
                                        z68Var.N(i2);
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
                        z68Var.N(i14);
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
                z68Var.N(i2);
            }
        }
    }

    @Override
    public final void g() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override
    public final void j(int i, long j) {
        this.u = j;
    }

    @Override
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.g = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 1);
        this.h = X0;
        this.v = X0;
        if (this.a) {
            o1fVar.a();
            o1fVar.b();
            axe X02 = yb4Var.X0(o1fVar.d, 5);
            this.i = X02;
            ct4 ct4Var = new ct4();
            o1fVar.b();
            ct4Var.a = o1fVar.e;
            ct4Var.r = sm7.n(this.f);
            ct4Var.s = sm7.n("application/id3");
            emb.u(ct4Var, X02);
            return;
        }
        this.i = new es3();
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }
}
