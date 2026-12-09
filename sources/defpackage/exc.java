package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class exc extends ilb {
    public t7d n;
    public int o;
    public boolean p;
    public fxc q;
    public wl8 r;

    @Override
    public final void a(long j) {
        boolean z;
        this.g = j;
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        fxc fxcVar = this.q;
        if (fxcVar != null) {
            i = fxcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(z58 z58Var) {
        int i;
        int i2 = 0;
        if ((z58Var.a[0] & 1) == 1) {
            return -1L;
        }
        t7d t7dVar = this.n;
        t7dVar.getClass();
        byte b = z58Var.a[0];
        fxc fxcVar = (fxc) t7dVar.a;
        wu5[] wu5VarArr = (wu5[]) t7dVar.d;
        if (wu5VarArr[(b >> 1) & (255 >>> (8 - hcf.a(wu5VarArr.length - 1)))].b) {
            i = fxcVar.f;
        } else {
            i = fxcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = z58Var.a;
        int length = bArr.length;
        int i4 = z58Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            z58Var.L(copyOf.length, copyOf);
        } else {
            z58Var.M(i4);
        }
        byte[] bArr2 = z58Var.a;
        int i5 = z58Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(z58 z58Var, long j, dq4 dq4Var) {
        t7d t7dVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((ur4) dq4Var.b).getClass();
            return false;
        }
        fxc fxcVar = this.q;
        int i5 = 4;
        if (fxcVar == null) {
            hcf.c(1, z58Var, false);
            z58Var.s();
            int A = z58Var.A();
            int s = z58Var.s();
            int o = z58Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = z58Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            z58Var.o();
            int A2 = z58Var.A();
            z58Var.A();
            this.q = new fxc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(z58Var.a, z58Var.c));
        } else {
            wl8 wl8Var = this.r;
            if (wl8Var == null) {
                this.r = hcf.b(z58Var, true, true);
            } else {
                int i6 = z58Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(z58Var.a, 0, bArr, 0, i6);
                short s2 = fxcVar.a;
                int i7 = 5;
                hcf.c(5, z58Var, false);
                int A3 = z58Var.A() + 1;
                kf1 kf1Var = new kf1(z58Var.a);
                int i8 = 3;
                kf1Var.n(z58Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (kf1Var.f(24) == 5653314) {
                            int f = kf1Var.f(16);
                            int f2 = kf1Var.f(24);
                            if (!kf1Var.e()) {
                                boolean e = kf1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (kf1Var.e()) {
                                            kf1Var.n(5);
                                        }
                                    } else {
                                        kf1Var.n(5);
                                    }
                                }
                            } else {
                                kf1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += kf1Var.f(hcf.a(f2 - i14))) {
                                }
                            }
                            int f3 = kf1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    kf1Var.n(32);
                                    kf1Var.n(32);
                                    int f4 = kf1Var.f(4) + 1;
                                    kf1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    kf1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw c68.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw c68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((kf1Var.d << 3) + kf1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = kf1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (kf1Var.f(16) != 0) {
                                throw c68.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = kf1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = kf1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = kf1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = kf1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = kf1Var.f(i12) + 1;
                                        int f10 = kf1Var.f(i10);
                                        if (f10 > 0) {
                                            kf1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            kf1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    kf1Var.n(i10);
                                    int f11 = kf1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            kf1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw c68.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                kf1Var.n(8);
                                kf1Var.n(16);
                                kf1Var.n(16);
                                kf1Var.n(6);
                                kf1Var.n(8);
                                int f12 = kf1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    kf1Var.n(i28);
                                    i29++;
                                    i28 = 8;
                                }
                            }
                            i18++;
                            i12 = 3;
                            i15 = 6;
                            i10 = 2;
                            i5 = 4;
                            i11 = 16;
                            i7 = 5;
                            i17 = 1;
                        }
                        int f13 = kf1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (kf1Var.f(16) <= 2) {
                                kf1Var.n(24);
                                kf1Var.n(24);
                                kf1Var.n(24);
                                int f14 = kf1Var.f(i15) + 1;
                                kf1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = kf1Var.f(3);
                                    if (kf1Var.e()) {
                                        i2 = kf1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            kf1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw c68.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = kf1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = kf1Var.f(16);
                            if (f17 != 0) {
                                ood.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (kf1Var.e()) {
                                    i = kf1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (kf1Var.e()) {
                                    int f18 = kf1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        kf1Var.n(hcf.a(i36));
                                        kf1Var.n(hcf.a(i36));
                                    }
                                }
                                if (kf1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            kf1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        kf1Var.n(8);
                                        kf1Var.n(8);
                                        kf1Var.n(8);
                                    }
                                } else {
                                    throw c68.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = kf1Var.f(6) + 1;
                        wu5[] wu5VarArr = new wu5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = kf1Var.e();
                            kf1Var.f(16);
                            kf1Var.f(16);
                            kf1Var.f(8);
                            wu5VarArr[i39] = new wu5((byte) 4, e2);
                        }
                        if (kf1Var.e()) {
                            t7dVar = new t7d(fxcVar, wl8Var, bArr, wu5VarArr);
                        } else {
                            throw c68.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        t7dVar = null;
        this.n = t7dVar;
        if (t7dVar == null) {
            return true;
        }
        fxc fxcVar2 = (fxc) t7dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(fxcVar2.g);
        arrayList.add((byte[]) t7dVar.c);
        xl7 a = gxc.a(cu5.r((String[]) ((wl8) t7dVar.b).b));
        tr4 tr4Var = new tr4();
        tr4Var.r = gm7.n("audio/ogg");
        tr4Var.s = gm7.n("audio/vorbis");
        tr4Var.i = fxcVar2.d;
        tr4Var.j = fxcVar2.c;
        tr4Var.M = fxcVar2.a;
        tr4Var.O = fxcVar2.b;
        tr4Var.v = arrayList;
        tr4Var.l = a;
        dq4Var.b = new ur4(tr4Var);
        return true;
    }

    @Override
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
