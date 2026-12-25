package defpackage;

import java.util.Arrays;
import java.util.Collections;
public final class pb implements d24 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public llc h;
    public llc i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public llc v;
    public long w;
    public final bh1 b = new bh1(7, new byte[7]);
    public final yd8 c = new yd8(Arrays.copyOf(x, 10));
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
    public final void a(yd8 yd8Var) {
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
        String str = swc.a;
        while (yd8Var.a() > 0) {
            byte b4 = this.j;
            yd8 yd8Var2 = this.c;
            byte b5 = 3;
            bh1 bh1Var = this.b;
            int i5 = 0;
            int i6 = 4;
            boolean z2 = true;
            int i7 = 1;
            if (b4 != 0) {
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 == 4) {
                                int min = Math.min(yd8Var.a(), this.t - this.k);
                                this.v.e(min, yd8Var);
                                int i8 = this.k + min;
                                this.k = i8;
                                if (i8 == this.t) {
                                    if (this.u == -9223372036854775807L) {
                                        z2 = false;
                                    }
                                    tjf.q(z2);
                                    this.v.a(this.u, 1, this.t, 0, null);
                                    this.u += this.w;
                                    this.j = (byte) 0;
                                    this.k = 0;
                                    this.l = (short) 256;
                                }
                            } else {
                                qac.e();
                                return;
                            }
                        } else {
                            if (this.m) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            byte[] bArr = bh1Var.b;
                            int min2 = Math.min(yd8Var.a(), i - this.k);
                            yd8Var.k(this.k, min2, bArr);
                            int i9 = this.k + min2;
                            this.k = i9;
                            if (i9 == i) {
                                bh1Var.l(0);
                                if (!this.r) {
                                    int f = bh1Var.f(2) + 1;
                                    if (f != 2) {
                                        b2e.g("AdtsReader", "Detected audio object type: " + f + ", but assuming AAC LC.");
                                        f = 2;
                                    }
                                    bh1Var.n(5);
                                    int f2 = bh1Var.f(3);
                                    int i10 = this.p;
                                    byte[] bArr2 = {(byte) (((f << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((f2 << 3) & 120))};
                                    g1 j = zr2.j(new bh1(2, bArr2), false);
                                    fx4 fx4Var = new fx4();
                                    fx4Var.a = this.g;
                                    fx4Var.r = lt7.n(this.f);
                                    fx4Var.s = lt7.n("audio/mp4a-latm");
                                    fx4Var.k = j.c;
                                    fx4Var.M = j.b;
                                    fx4Var.O = j.a;
                                    fx4Var.v = Collections.singletonList(bArr2);
                                    fx4Var.d = this.d;
                                    fx4Var.f = this.e;
                                    gx4 gx4Var = new gx4(fx4Var);
                                    this.s = 1024000000 / gx4Var.P;
                                    this.h.g(gx4Var);
                                    this.r = true;
                                } else {
                                    bh1Var.n(10);
                                }
                                bh1Var.n(4);
                                int f3 = bh1Var.f(13);
                                int i11 = f3 - 7;
                                if (this.m) {
                                    i11 = f3 - 9;
                                }
                                llc llcVar = this.h;
                                long j2 = this.s;
                                this.j = (byte) 4;
                                this.k = 0;
                                this.v = llcVar;
                                this.w = j2;
                                this.t = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = yd8Var2.a;
                        int min3 = Math.min(yd8Var.a(), 10 - this.k);
                        yd8Var.k(this.k, min3, bArr3);
                        int i12 = this.k + min3;
                        this.k = i12;
                        if (i12 == 10) {
                            this.i.e(10, yd8Var2);
                            yd8Var2.N(6);
                            llc llcVar2 = this.i;
                            this.j = (byte) 4;
                            this.k = 10;
                            this.v = llcVar2;
                            this.w = 0L;
                            this.t = yd8Var2.z() + 10;
                        }
                    }
                } else if (yd8Var.a() != 0) {
                    bh1Var.b[0] = yd8Var.a[yd8Var.b];
                    bh1Var.l(2);
                    int f4 = bh1Var.f(4);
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
                byte[] bArr4 = yd8Var.a;
                int i14 = yd8Var.b;
                int i15 = yd8Var.c;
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
                            yd8Var.N(i14);
                            byte[] bArr5 = bh1Var.b;
                            if (yd8Var.a() >= i7) {
                                yd8Var.k(i5, i7, bArr5);
                                bh1Var.l(i6);
                                int f5 = bh1Var.f(i7);
                                int i18 = this.o;
                                if (i18 == -1 || f5 == i18) {
                                    if (this.p != -1) {
                                        byte[] bArr6 = bh1Var.b;
                                        if (yd8Var.a() < i7) {
                                            break;
                                        }
                                        yd8Var.k(i5, i7, bArr6);
                                        bh1Var.l(2);
                                        i4 = 4;
                                        if (bh1Var.f(4) == this.p) {
                                            yd8Var.N(i2);
                                        }
                                    } else {
                                        i4 = 4;
                                    }
                                    byte[] bArr7 = bh1Var.b;
                                    if (yd8Var.a() < i4) {
                                        break;
                                    }
                                    yd8Var.k(i5, i4, bArr7);
                                    bh1Var.l(14);
                                    int f6 = bh1Var.f(13);
                                    if (f6 >= 7) {
                                        byte[] bArr8 = yd8Var.a;
                                        int i19 = yd8Var.c;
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
                                        yd8Var2.N(0);
                                        yd8Var.N(i2);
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
                        yd8Var.N(i14);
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
                yd8Var.N(i2);
            }
        }
    }

    @Override
    public final void c() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override
    public final void f(int i, long j) {
        this.u = j;
    }

    @Override
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.g = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 1);
        this.h = m1;
        this.v = m1;
        if (this.a) {
            iqcVar.a();
            iqcVar.b();
            llc m12 = tf4Var.m1(iqcVar.d, 5);
            this.i = m12;
            fx4 fx4Var = new fx4();
            iqcVar.b();
            fx4Var.a = iqcVar.e;
            fx4Var.r = lt7.n(this.f);
            fx4Var.s = lt7.n("application/id3");
            bxb.t(fx4Var, m12);
            return;
        }
        this.i = new jv3();
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }
}
