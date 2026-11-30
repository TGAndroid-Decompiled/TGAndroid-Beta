package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class osc extends sgb {
    public nca n;
    public int o;
    public boolean p;
    public psc q;
    public eb9 r;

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
        psc pscVar = this.q;
        if (pscVar != null) {
            i = pscVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(i18 i18Var) {
        int i;
        int i2 = 0;
        if ((i18Var.a[0] & 1) == 1) {
            return -1L;
        }
        nca ncaVar = this.n;
        ncaVar.getClass();
        byte b = i18Var.a[0];
        psc pscVar = (psc) ncaVar.a;
        mr5[] mr5VarArr = (mr5[]) ncaVar.d;
        if (mr5VarArr[(b >> 1) & (255 >>> (8 - k7f.a(mr5VarArr.length - 1)))].b) {
            i = pscVar.f;
        } else {
            i = pscVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = i18Var.a;
        int length = bArr.length;
        int i4 = i18Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            i18Var.L(copyOf.length, copyOf);
        } else {
            i18Var.M(i4);
        }
        byte[] bArr2 = i18Var.a;
        int i5 = i18Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(i18 i18Var, long j, gbb gbbVar) {
        nca ncaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((np4) gbbVar.b).getClass();
            return false;
        }
        psc pscVar = this.q;
        int i5 = 4;
        if (pscVar == null) {
            k7f.c(1, i18Var, false);
            i18Var.s();
            int A = i18Var.A();
            int s = i18Var.s();
            int o = i18Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = i18Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            i18Var.o();
            int A2 = i18Var.A();
            i18Var.A();
            this.q = new psc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(i18Var.a, i18Var.c));
        } else {
            eb9 eb9Var = this.r;
            if (eb9Var == null) {
                this.r = k7f.b(i18Var, true, true);
            } else {
                int i6 = i18Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(i18Var.a, 0, bArr, 0, i6);
                short s2 = pscVar.a;
                int i7 = 5;
                k7f.c(5, i18Var, false);
                int A3 = i18Var.A() + 1;
                ae1 ae1Var = new ae1(i18Var.a);
                int i8 = 3;
                ae1Var.n(i18Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (ae1Var.f(24) == 5653314) {
                            int f = ae1Var.f(16);
                            int f2 = ae1Var.f(24);
                            if (!ae1Var.e()) {
                                boolean e = ae1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (ae1Var.e()) {
                                            ae1Var.n(5);
                                        }
                                    } else {
                                        ae1Var.n(5);
                                    }
                                }
                            } else {
                                ae1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += ae1Var.f(k7f.a(f2 - i14))) {
                                }
                            }
                            int f3 = ae1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    ae1Var.n(32);
                                    ae1Var.n(32);
                                    int f4 = ae1Var.f(4) + 1;
                                    ae1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    ae1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw l18.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw l18.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ae1Var.d << 3) + ae1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = ae1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (ae1Var.f(16) != 0) {
                                throw l18.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = ae1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = ae1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = ae1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = ae1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = ae1Var.f(i12) + 1;
                                        int f10 = ae1Var.f(i10);
                                        if (f10 > 0) {
                                            ae1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            ae1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    ae1Var.n(i10);
                                    int f11 = ae1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            ae1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw l18.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                ae1Var.n(8);
                                ae1Var.n(16);
                                ae1Var.n(16);
                                ae1Var.n(6);
                                ae1Var.n(8);
                                int f12 = ae1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    ae1Var.n(i28);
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
                        int f13 = ae1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (ae1Var.f(16) <= 2) {
                                ae1Var.n(24);
                                ae1Var.n(24);
                                ae1Var.n(24);
                                int f14 = ae1Var.f(i15) + 1;
                                ae1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = ae1Var.f(3);
                                    if (ae1Var.e()) {
                                        i2 = ae1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            ae1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw l18.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = ae1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = ae1Var.f(16);
                            if (f17 != 0) {
                                xjd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (ae1Var.e()) {
                                    i = ae1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (ae1Var.e()) {
                                    int f18 = ae1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        ae1Var.n(k7f.a(i36));
                                        ae1Var.n(k7f.a(i36));
                                    }
                                }
                                if (ae1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            ae1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        ae1Var.n(8);
                                        ae1Var.n(8);
                                        ae1Var.n(8);
                                    }
                                } else {
                                    throw l18.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = ae1Var.f(6) + 1;
                        mr5[] mr5VarArr = new mr5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = ae1Var.e();
                            ae1Var.f(16);
                            ae1Var.f(16);
                            ae1Var.f(8);
                            mr5VarArr[i39] = new mr5((byte) 4, e2);
                        }
                        if (ae1Var.e()) {
                            ncaVar = new nca(pscVar, eb9Var, bArr, mr5VarArr);
                        } else {
                            throw l18.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        ncaVar = null;
        this.n = ncaVar;
        if (ncaVar == null) {
            return true;
        }
        psc pscVar2 = (psc) ncaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(pscVar2.g);
        arrayList.add((byte[]) ncaVar.c);
        fi7 a = qsc.a(sq5.r((String[]) ((eb9) ncaVar.b).b));
        mp4 mp4Var = new mp4();
        mp4Var.r = oi7.n("audio/ogg");
        mp4Var.s = oi7.n("audio/vorbis");
        mp4Var.i = pscVar2.d;
        mp4Var.j = pscVar2.c;
        mp4Var.M = pscVar2.a;
        mp4Var.O = pscVar2.b;
        mp4Var.v = arrayList;
        mp4Var.l = a;
        gbbVar.b = new np4(mp4Var);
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
