package defpackage;

import j$.util.Objects;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
public final class ty3 implements e24 {
    public final ye8 a;
    public final String c;
    public final int d;
    public String e;
    public vmc f;
    public int h;
    public int i;
    public int j;
    public long k;
    public ix4 l;
    public int m;
    public int n;
    public int o;
    public boolean r;
    public boolean u;
    public boolean v;
    public byte g = 0;
    public long s = -9223372036854775807L;
    public long t = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int p = -1;
    public int q = -1;

    public ty3(String str, int i, int i2) {
        this.a = new ye8(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    @Override
    public final void a(ye8 ye8Var) {
        boolean z;
        char c;
        char c2;
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11;
        int i12;
        this.f.getClass();
        while (ye8Var.a() > 0) {
            byte b3 = this.g;
            long j2 = -9223372036854775807L;
            ye8 ye8Var2 = this.a;
            switch (b3) {
                case 0:
                    while (true) {
                        if (ye8Var.a() > 0) {
                            int i13 = this.j << 8;
                            this.j = i13;
                            int A = i13 | ye8Var.A();
                            this.j = A;
                            int c3 = wsc.c(A);
                            this.o = c3;
                            if (c3 != 0) {
                                h(this.j);
                                this.j = 0;
                                if (this.v && this.o == 2) {
                                    this.h = 0;
                                    break;
                                } else {
                                    int i14 = this.o;
                                    if (i14 == 1) {
                                        this.v = false;
                                    }
                                    if (i14 != 3 && i14 != 4) {
                                        if (i14 == 1) {
                                            this.g = (byte) 1;
                                            break;
                                        } else {
                                            this.g = (byte) 2;
                                            break;
                                        }
                                    } else {
                                        this.g = (byte) 4;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!b(ye8Var, ye8Var2.a, 18)) {
                        break;
                    } else {
                        this.u = true;
                        byte[] bArr = ye8Var2.a;
                        if (this.l == null) {
                            String str = this.e;
                            dh1 d = wsc.d(bArr);
                            d.n(60);
                            int i15 = wsc.a[d.f(6)];
                            int i16 = wsc.b[d.f(4)];
                            c2 = 7;
                            int f = d.f(5);
                            c = 5;
                            if (f >= 29) {
                                i3 = -1;
                            } else {
                                i3 = (wsc.c[f] * 1000) / 2;
                            }
                            d.n(10);
                            if (d.f(2) > 0) {
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            int i17 = i15 + i4;
                            hx4 hx4Var = new hx4();
                            hx4Var.a = str;
                            hx4Var.r = zt7.n("video/mp2t");
                            hx4Var.s = zt7.n("audio/vnd.dts");
                            hx4Var.i = i3;
                            hx4Var.M = i17;
                            hx4Var.O = i16;
                            hx4Var.w = null;
                            hx4Var.d = this.c;
                            hx4Var.f = this.d;
                            this.l = new ix4(hx4Var);
                            this.r = true;
                        } else {
                            c = 5;
                            c2 = 7;
                        }
                        this.m = wsc.b(bArr);
                        byte b4 = bArr[0];
                        if (b4 != -2) {
                            if (b4 != -1) {
                                if (b4 != 31) {
                                    i = (bArr[4] & 1) << 6;
                                    b = bArr[c];
                                } else {
                                    i = (bArr[c] & 7) << 4;
                                    b2 = bArr[6];
                                }
                            } else {
                                i = (bArr[4] & 7) << 4;
                                b2 = bArr[c2];
                            }
                            i2 = b2 & 60;
                            this.k = oef.b(ayc.e0(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                            ye8Var2.N(0);
                            this.f.e(18, ye8Var2);
                            this.g = (byte) 6;
                            break;
                        } else {
                            i = (bArr[c] & 1) << 6;
                            b = bArr[4];
                        }
                        i2 = b & 252;
                        this.k = oef.b(ayc.e0(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                        ye8Var2.N(0);
                        this.f.e(18, ye8Var2);
                        this.g = (byte) 6;
                    }
                case 2:
                    if (b(ye8Var, ye8Var2.a, 7)) {
                        dh1 d2 = wsc.d(ye8Var2.a);
                        d2.n(42);
                        if (d2.e()) {
                            i5 = 12;
                        } else {
                            i5 = 8;
                        }
                        this.p = d2.f(i5) + 1;
                        this.g = (byte) 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (b(ye8Var, ye8Var2.a, this.p)) {
                        uy3 h = wsc.h(ye8Var2.a);
                        i(h);
                        this.m = h.d;
                        long j3 = h.e;
                        if (j3 != -9223372036854775807L) {
                            this.k = j3;
                        }
                        ye8Var2.N(0);
                        this.f.e(this.p, ye8Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (b(ye8Var, ye8Var2.a, 6)) {
                        dh1 d3 = wsc.d(ye8Var2.a);
                        d3.n(32);
                        int i18 = wsc.i(d3, wsc.i) + 1;
                        this.q = i18;
                        int i19 = this.h;
                        if (i19 > i18) {
                            int i20 = i19 - i18;
                            this.h = i19 - i20;
                            ye8Var.N(ye8Var.b - i20);
                        }
                        this.g = (byte) 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (b(ye8Var, ye8Var2.a, this.q)) {
                        byte[] bArr2 = ye8Var2.a;
                        dh1 d4 = wsc.d(bArr2);
                        if (d4.f(32) == 1078008818) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        int i21 = wsc.i(d4, wsc.e);
                        int i22 = i21 + 1;
                        if (i6 != 0) {
                            if (d4.e()) {
                                j = -9223372036854775807L;
                                int i23 = i21 - 1;
                                int i24 = ((bArr2[i23] << 8) & 65535) | (bArr2[i21] & 255);
                                String str2 = ayc.a;
                                int i25 = 65535;
                                for (int i26 = 0; i26 < i23; i26++) {
                                    byte b5 = bArr2[i26];
                                    int[] iArr = ayc.k;
                                    int i27 = (((i25 << 4) & 65535) ^ iArr[(((i25 >> 12) & 255) ^ ((b5 & 255) >> 4)) & 255]) & 65535;
                                    i25 = (((i27 << 4) & 65535) ^ iArr[(((i27 >> 12) & 255) ^ (b5 & 15)) & 255]) & 65535;
                                }
                                if (i24 == i25) {
                                    int f2 = d4.f(2);
                                    if (f2 != 0) {
                                        if (f2 != 1) {
                                            if (f2 == 2) {
                                                i9 = 384;
                                            } else {
                                                throw bf8.a("Unsupported base duration index in DTS UHD header: " + f2, null);
                                            }
                                        } else {
                                            i9 = 480;
                                        }
                                    } else {
                                        i9 = 512;
                                    }
                                    int f3 = (d4.f(3) + 1) * i9;
                                    int f4 = d4.f(2);
                                    if (f4 != 0) {
                                        if (f4 != 1) {
                                            if (f4 == 2) {
                                                i10 = 48000;
                                            } else {
                                                throw bf8.a("Unsupported clock rate index in DTS UHD header: " + f4, null);
                                            }
                                        } else {
                                            i10 = 44100;
                                        }
                                    } else {
                                        i10 = 32000;
                                    }
                                    if (d4.e()) {
                                        d4.n(36);
                                    }
                                    i7 = (1 << d4.f(2)) * i10;
                                    j2 = ayc.g0(f3, 1000000L, i10, RoundingMode.DOWN);
                                } else {
                                    throw bf8.a("CRC check failed", null);
                                }
                            } else {
                                throw bf8.d("Only supports full channel mask-based audio presentation");
                            }
                        } else {
                            j = -9223372036854775807L;
                            i7 = -2147483647;
                        }
                        int i28 = i7;
                        int i29 = 0;
                        for (int i30 = 0; i30 < i6; i30++) {
                            i29 += wsc.i(d4, wsc.f);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i6 != 0) {
                            atomicInteger.set(wsc.i(d4, wsc.g));
                        }
                        if (atomicInteger.get() != 0) {
                            i8 = wsc.i(d4, wsc.h);
                        } else {
                            i8 = 0;
                        }
                        int i31 = i29 + i8 + i22;
                        uy3 uy3Var = new uy3("audio/vnd.dts.uhd;profile=p2", 2, i28, i31, j2);
                        if (this.o == 3) {
                            i(uy3Var);
                        }
                        this.m = i31;
                        if (j2 == j) {
                            j2 = 0;
                        }
                        this.k = j2;
                        ye8Var2.N(0);
                        this.f.e(this.q, ye8Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(ye8Var.a(), this.m - this.h);
                    this.f.e(min, ye8Var);
                    int i32 = this.h + min;
                    this.h = i32;
                    int i33 = this.m;
                    if (i32 != i33) {
                        break;
                    } else if (this.o == 1) {
                        this.n = i33;
                        this.h = 0;
                        this.i = 0;
                        this.g = (byte) 7;
                        break;
                    } else {
                        if (this.s != -9223372036854775807L) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        alf.q(z2);
                        int i34 = this.m;
                        int i35 = this.o;
                        if (i35 == 2) {
                            i11 = this.n;
                        } else {
                            i11 = 0;
                        }
                        int i36 = i34 + i11;
                        long j4 = this.s;
                        vmc vmcVar = this.f;
                        if (i35 == 4) {
                            i12 = 0;
                        } else {
                            i12 = 1;
                        }
                        vmcVar.a(j4, i12, i36, 0, null);
                        this.s += this.k;
                        long j5 = this.t;
                        if (j5 != -9223372036854775807L) {
                            if (j5 != j4) {
                                this.s = j5;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        this.g = (byte) 0;
                        break;
                    }
                case 7:
                    while (ye8Var.a() > 0 && this.h < 4) {
                        int i37 = this.i << 8;
                        this.i = i37;
                        this.i = i37 | ye8Var.A();
                        this.h++;
                    }
                    if (this.h != 4) {
                        break;
                    } else if (wsc.c(this.i) == 2) {
                        h(this.i);
                        this.o = 2;
                        this.i = 0;
                        this.g = (byte) 2;
                        break;
                    } else {
                        if (this.r) {
                            vmc vmcVar2 = this.f;
                            ix4 ix4Var = this.l;
                            ix4Var.getClass();
                            vmcVar2.g(ix4Var);
                            this.r = false;
                        }
                        if (this.s != -9223372036854775807L) {
                            z = true;
                        } else {
                            z = false;
                        }
                        alf.q(z);
                        long j6 = this.s;
                        this.f.a(j6, 1, this.n, 0, null);
                        this.s += this.k;
                        long j7 = this.t;
                        if (j7 != -9223372036854775807L) {
                            if (j7 != j6) {
                                this.s = j7;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        int i38 = this.i;
                        this.j = i38;
                        this.i = 0;
                        int c4 = wsc.c(i38);
                        this.o = c4;
                        if (c4 != 3 && c4 != 4) {
                            if (c4 == 1) {
                                h(this.j);
                                this.j = 0;
                                this.g = (byte) 1;
                                break;
                            } else {
                                this.h = 0;
                                this.g = (byte) 0;
                                break;
                            }
                        } else {
                            h(this.j);
                            this.j = 0;
                            this.g = (byte) 4;
                            break;
                        }
                    }
                default:
                    w5c.e();
                    return;
            }
        }
    }

    public final boolean b(ye8 ye8Var, byte[] bArr, int i) {
        int min = Math.min(ye8Var.a(), i - this.h);
        ye8Var.k(this.h, min, bArr);
        int i2 = this.h + min;
        this.h = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c() {
        this.g = (byte) 0;
        this.h = 0;
        this.j = 0;
        this.i = 0;
        this.n = 0;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.b.set(0);
        this.r = false;
        this.v = this.u;
    }

    @Override
    public final void e() {
        if (this.g == 7) {
            this.f.getClass();
            if (this.r) {
                vmc vmcVar = this.f;
                ix4 ix4Var = this.l;
                ix4Var.getClass();
                vmcVar.g(ix4Var);
                this.r = false;
            }
            long j = this.s;
            if (j != -9223372036854775807L) {
                this.f.a(j, 1, this.n, 0, null);
                this.s += this.k;
            }
            this.n = 0;
            this.h = 0;
            this.j = 0;
            this.i = 0;
            this.g = (byte) 0;
        }
    }

    @Override
    public final void f(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.g != 0) {
                this.t = j;
                return;
            }
            this.s = j;
            this.t = -9223372036854775807L;
        }
    }

    @Override
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.e = rrcVar.e;
        rrcVar.b();
        this.f = vf4Var.n1(rrcVar.d, 1);
    }

    public final void h(int i) {
        byte[] bArr = this.a.a;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.h = 4;
    }

    public final void i(uy3 uy3Var) {
        hx4 a;
        int i = uy3Var.b;
        int i2 = uy3Var.c;
        if (i != -2147483647 && i2 != -1) {
            String str = uy3Var.a;
            if (str == null) {
                ix4 ix4Var = this.l;
                if (ix4Var != null) {
                    str = ix4Var.t;
                } else {
                    str = null;
                }
            }
            ix4 ix4Var2 = this.l;
            if (ix4Var2 == null || this.r || i2 != ix4Var2.N || i != ix4Var2.P || !Objects.equals(str, ix4Var2.t)) {
                ix4 ix4Var3 = this.l;
                if (ix4Var3 == null) {
                    a = new hx4();
                } else {
                    a = ix4Var3.a();
                }
                a.a = this.e;
                a.r = zt7.n("video/mp2t");
                a.s = zt7.n(str);
                a.M = i2;
                a.O = i;
                a.d = this.c;
                a.f = this.d;
                ix4 ix4Var4 = new ix4(a);
                this.l = ix4Var4;
                this.f.g(ix4Var4);
                this.r = false;
            }
        }
    }

    @Override
    public final void d() {
    }
}
