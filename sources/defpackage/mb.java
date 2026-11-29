package defpackage;

import java.util.Arrays;
import java.util.Collections;
public final class mb implements fw3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public y4c h;
    public y4c i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public y4c v;
    public long w;
    public final ze1 b = new ze1(7, new byte[7]);
    public final n08 c = new n08(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public mb(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    @Override
    public final void b(n08 n08Var) {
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
        String str = ifc.a;
        while (n08Var.a() > 0) {
            byte b4 = this.j;
            n08 n08Var2 = this.c;
            byte b5 = 3;
            ze1 ze1Var = this.b;
            int i5 = 0;
            int i6 = 4;
            boolean z2 = true;
            int i7 = 1;
            if (b4 != 0) {
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 == 4) {
                                int min = Math.min(n08Var.a(), this.t - this.k);
                                this.v.e(min, n08Var);
                                int i8 = this.k + min;
                                this.k = i8;
                                if (i8 == this.t) {
                                    if (this.u == -9223372036854775807L) {
                                        z2 = false;
                                    }
                                    kze.p(z2);
                                    this.v.a(this.u, 1, this.t, 0, null);
                                    this.u += this.w;
                                    this.j = (byte) 0;
                                    this.k = 0;
                                    this.l = (short) 256;
                                }
                            } else {
                                okb.c();
                                return;
                            }
                        } else {
                            if (this.m) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            byte[] bArr = ze1Var.b;
                            int min2 = Math.min(n08Var.a(), i - this.k);
                            n08Var.k(this.k, min2, bArr);
                            int i9 = this.k + min2;
                            this.k = i9;
                            if (i9 == i) {
                                ze1Var.l(0);
                                if (!this.r) {
                                    int f = ze1Var.f(2) + 1;
                                    if (f != 2) {
                                        rid.f("AdtsReader", "Detected audio object type: " + f + ", but assuming AAC LC.");
                                        f = 2;
                                    }
                                    ze1Var.n(5);
                                    int f2 = ze1Var.f(3);
                                    int i10 = this.p;
                                    byte[] bArr2 = {(byte) (((f << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((f2 << 3) & 120))};
                                    h1 j = po2.j(new ze1(2, bArr2), false);
                                    mp4 mp4Var = new mp4();
                                    mp4Var.a = this.g;
                                    mp4Var.r = hi7.n(this.f);
                                    mp4Var.s = hi7.n("audio/mp4a-latm");
                                    mp4Var.k = j.c;
                                    mp4Var.M = j.b;
                                    mp4Var.O = j.a;
                                    mp4Var.v = Collections.singletonList(bArr2);
                                    mp4Var.d = this.d;
                                    mp4Var.f = this.e;
                                    np4 np4Var = new np4(mp4Var);
                                    this.s = 1024000000 / np4Var.P;
                                    this.h.g(np4Var);
                                    this.r = true;
                                } else {
                                    ze1Var.n(10);
                                }
                                ze1Var.n(4);
                                int f3 = ze1Var.f(13);
                                int i11 = f3 - 7;
                                if (this.m) {
                                    i11 = f3 - 9;
                                }
                                y4c y4cVar = this.h;
                                long j2 = this.s;
                                this.j = (byte) 4;
                                this.k = 0;
                                this.v = y4cVar;
                                this.w = j2;
                                this.t = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = n08Var2.a;
                        int min3 = Math.min(n08Var.a(), 10 - this.k);
                        n08Var.k(this.k, min3, bArr3);
                        int i12 = this.k + min3;
                        this.k = i12;
                        if (i12 == 10) {
                            this.i.e(10, n08Var2);
                            n08Var2.N(6);
                            y4c y4cVar2 = this.i;
                            this.j = (byte) 4;
                            this.k = 10;
                            this.v = y4cVar2;
                            this.w = 0L;
                            this.t = n08Var2.z() + 10;
                        }
                    }
                } else if (n08Var.a() != 0) {
                    ze1Var.b[0] = n08Var.a[n08Var.b];
                    ze1Var.l(2);
                    int f4 = ze1Var.f(4);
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
                byte[] bArr4 = n08Var.a;
                int i14 = n08Var.b;
                int i15 = n08Var.c;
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
                            n08Var.N(i14);
                            byte[] bArr5 = ze1Var.b;
                            if (n08Var.a() >= i7) {
                                n08Var.k(i5, i7, bArr5);
                                ze1Var.l(i6);
                                int f5 = ze1Var.f(i7);
                                int i18 = this.o;
                                if (i18 == -1 || f5 == i18) {
                                    if (this.p != -1) {
                                        byte[] bArr6 = ze1Var.b;
                                        if (n08Var.a() < i7) {
                                            break;
                                        }
                                        n08Var.k(i5, i7, bArr6);
                                        ze1Var.l(2);
                                        i4 = 4;
                                        if (ze1Var.f(4) == this.p) {
                                            n08Var.N(i2);
                                        }
                                    } else {
                                        i4 = 4;
                                    }
                                    byte[] bArr7 = ze1Var.b;
                                    if (n08Var.a() < i4) {
                                        break;
                                    }
                                    n08Var.k(i5, i4, bArr7);
                                    ze1Var.l(14);
                                    int f6 = ze1Var.f(13);
                                    if (f6 >= 7) {
                                        byte[] bArr8 = n08Var.a;
                                        int i19 = n08Var.c;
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
                                        n08Var2.N(0);
                                        n08Var.N(i2);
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
                        n08Var.N(i14);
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
                n08Var.N(i2);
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
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.g = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 1);
        this.h = e0;
        this.v = e0;
        if (this.a) {
            m9cVar.a();
            m9cVar.b();
            y4c e02 = j94Var.e0(m9cVar.d, 5);
            this.i = e02;
            mp4 mp4Var = new mp4();
            m9cVar.b();
            mp4Var.a = m9cVar.e;
            mp4Var.r = hi7.n(this.f);
            mp4Var.s = hi7.n("application/id3");
            yqb.v(mp4Var, e02);
            return;
        }
        this.i = new wp3();
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
