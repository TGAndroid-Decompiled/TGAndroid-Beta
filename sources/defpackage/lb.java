package defpackage;

import java.util.Arrays;
import java.util.Collections;
public final class lb implements kw3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public a7c h;
    public a7c i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public a7c v;
    public long w;
    public final ne1 b = new ne1(7, new byte[7]);
    public final m28 c = new m28(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public lb(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    @Override
    public final void b(m28 m28Var) {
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
        String str = jhc.a;
        while (m28Var.a() > 0) {
            byte b4 = this.j;
            m28 m28Var2 = this.c;
            byte b5 = 3;
            ne1 ne1Var = this.b;
            int i5 = 0;
            int i6 = 4;
            boolean z2 = true;
            int i7 = 1;
            if (b4 != 0) {
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 3) {
                            if (b4 == 4) {
                                int min = Math.min(m28Var.a(), this.t - this.k);
                                this.v.e(min, m28Var);
                                int i8 = this.k + min;
                                this.k = i8;
                                if (i8 == this.t) {
                                    if (this.u == -9223372036854775807L) {
                                        z2 = false;
                                    }
                                    x1f.p(z2);
                                    this.v.a(this.u, 1, this.t, 0, null);
                                    this.u += this.w;
                                    this.j = (byte) 0;
                                    this.k = 0;
                                    this.l = (short) 256;
                                }
                            } else {
                                qmb.c();
                                return;
                            }
                        } else {
                            if (this.m) {
                                i = 7;
                            } else {
                                i = 5;
                            }
                            byte[] bArr = ne1Var.b;
                            int min2 = Math.min(m28Var.a(), i - this.k);
                            m28Var.k(this.k, min2, bArr);
                            int i9 = this.k + min2;
                            this.k = i9;
                            if (i9 == i) {
                                ne1Var.l(0);
                                if (!this.r) {
                                    int f = ne1Var.f(2) + 1;
                                    if (f != 2) {
                                        ald.f("AdtsReader", "Detected audio object type: " + f + ", but assuming AAC LC.");
                                        f = 2;
                                    }
                                    ne1Var.n(5);
                                    int f2 = ne1Var.f(3);
                                    int i10 = this.p;
                                    byte[] bArr2 = {(byte) (((f << 3) & 248) | ((i10 >> 1) & 7)), (byte) (((i10 << 7) & 128) | ((f2 << 3) & 120))};
                                    h1 j = lo2.j(new ne1(2, bArr2), false);
                                    jq4 jq4Var = new jq4();
                                    jq4Var.a = this.g;
                                    jq4Var.r = pj7.n(this.f);
                                    jq4Var.s = pj7.n("audio/mp4a-latm");
                                    jq4Var.k = j.c;
                                    jq4Var.M = j.b;
                                    jq4Var.O = j.a;
                                    jq4Var.v = Collections.singletonList(bArr2);
                                    jq4Var.d = this.d;
                                    jq4Var.f = this.e;
                                    kq4 kq4Var = new kq4(jq4Var);
                                    this.s = 1024000000 / kq4Var.P;
                                    this.h.g(kq4Var);
                                    this.r = true;
                                } else {
                                    ne1Var.n(10);
                                }
                                ne1Var.n(4);
                                int f3 = ne1Var.f(13);
                                int i11 = f3 - 7;
                                if (this.m) {
                                    i11 = f3 - 9;
                                }
                                a7c a7cVar = this.h;
                                long j2 = this.s;
                                this.j = (byte) 4;
                                this.k = 0;
                                this.v = a7cVar;
                                this.w = j2;
                                this.t = i11;
                            }
                        }
                    } else {
                        byte[] bArr3 = m28Var2.a;
                        int min3 = Math.min(m28Var.a(), 10 - this.k);
                        m28Var.k(this.k, min3, bArr3);
                        int i12 = this.k + min3;
                        this.k = i12;
                        if (i12 == 10) {
                            this.i.e(10, m28Var2);
                            m28Var2.N(6);
                            a7c a7cVar2 = this.i;
                            this.j = (byte) 4;
                            this.k = 10;
                            this.v = a7cVar2;
                            this.w = 0L;
                            this.t = m28Var2.z() + 10;
                        }
                    }
                } else if (m28Var.a() != 0) {
                    ne1Var.b[0] = m28Var.a[m28Var.b];
                    ne1Var.l(2);
                    int f4 = ne1Var.f(4);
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
                byte[] bArr4 = m28Var.a;
                int i14 = m28Var.b;
                int i15 = m28Var.c;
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
                            m28Var.N(i14);
                            byte[] bArr5 = ne1Var.b;
                            if (m28Var.a() >= i7) {
                                m28Var.k(i5, i7, bArr5);
                                ne1Var.l(i6);
                                int f5 = ne1Var.f(i7);
                                int i18 = this.o;
                                if (i18 == -1 || f5 == i18) {
                                    if (this.p != -1) {
                                        byte[] bArr6 = ne1Var.b;
                                        if (m28Var.a() < i7) {
                                            break;
                                        }
                                        m28Var.k(i5, i7, bArr6);
                                        ne1Var.l(2);
                                        i4 = 4;
                                        if (ne1Var.f(4) == this.p) {
                                            m28Var.N(i2);
                                        }
                                    } else {
                                        i4 = 4;
                                    }
                                    byte[] bArr7 = ne1Var.b;
                                    if (m28Var.a() < i4) {
                                        break;
                                    }
                                    m28Var.k(i5, i4, bArr7);
                                    ne1Var.l(14);
                                    int f6 = ne1Var.f(13);
                                    if (f6 >= 7) {
                                        byte[] bArr8 = m28Var.a;
                                        int i19 = m28Var.c;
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
                                        m28Var2.N(0);
                                        m28Var.N(i2);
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
                        m28Var.N(i14);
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
                m28Var.N(i2);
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
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.g = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 1);
        this.h = c0;
        this.v = c0;
        if (this.a) {
            nbcVar.a();
            nbcVar.b();
            a7c c02 = n94Var.c0(nbcVar.d, 5);
            this.i = c02;
            jq4 jq4Var = new jq4();
            nbcVar.b();
            jq4Var.a = nbcVar.e;
            jq4Var.r = pj7.n(this.f);
            jq4Var.s = pj7.n("application/id3");
            nsb.w(jq4Var, c02);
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
