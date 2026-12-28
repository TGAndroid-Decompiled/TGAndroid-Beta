package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class plf extends zkb {
    public ewf n;
    public int o;
    public boolean p;
    public rlf q;
    public qlf r;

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
        rlf rlfVar = this.q;
        if (rlfVar != null) {
            i = rlfVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(z68 z68Var) {
        int i;
        int i2 = 0;
        if ((z68Var.a[0] & 1) == 1) {
            return -1L;
        }
        ewf ewfVar = this.n;
        ewfVar.getClass();
        byte b = z68Var.a[0];
        rlf rlfVar = (rlf) ewfVar.b;
        zv5[] zv5VarArr = (zv5[]) ewfVar.e;
        if (zv5VarArr[(b >> 1) & (255 >>> (8 - j2i.a(zv5VarArr.length - 1)))].b) {
            i = rlfVar.f;
        } else {
            i = rlfVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = z68Var.a;
        int length = bArr.length;
        int i4 = z68Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            z68Var.L(copyOf.length, copyOf);
        } else {
            z68Var.M(i4);
        }
        byte[] bArr2 = z68Var.a;
        int i5 = z68Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(z68 z68Var, long j, ck9 ck9Var) {
        ewf ewfVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((dt4) ck9Var.b).getClass();
            return false;
        }
        rlf rlfVar = this.q;
        int i5 = 4;
        if (rlfVar == null) {
            j2i.c(1, z68Var, false);
            z68Var.s();
            int A = z68Var.A();
            int s = z68Var.s();
            int o = z68Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = z68Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            z68Var.o();
            int A2 = z68Var.A();
            z68Var.A();
            this.q = new rlf(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(z68Var.a, z68Var.c));
        } else {
            qlf qlfVar = this.r;
            if (qlfVar == null) {
                this.r = j2i.b(z68Var, true, true);
            } else {
                int i6 = z68Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(z68Var.a, 0, bArr, 0, i6);
                short s2 = rlfVar.a;
                int i7 = 5;
                j2i.c(5, z68Var, false);
                int A3 = z68Var.A() + 1;
                of1 of1Var = new of1(z68Var.a);
                int i8 = 3;
                of1Var.n(z68Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = i8;
                    int i12 = 16;
                    if (i9 < A3) {
                        if (of1Var.f(24) == 5653314) {
                            int f = of1Var.f(16);
                            int f2 = of1Var.f(24);
                            if (!of1Var.e()) {
                                boolean e = of1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (of1Var.e()) {
                                            of1Var.n(i7);
                                        }
                                    } else {
                                        of1Var.n(i7);
                                    }
                                }
                            } else {
                                of1Var.n(i7);
                                for (int i14 = 0; i14 < f2; i14 += of1Var.f(j2i.a(f2 - i14))) {
                                }
                            }
                            int f3 = of1Var.f(i5);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    of1Var.n(32);
                                    of1Var.n(32);
                                    int f4 = of1Var.f(i5) + 1;
                                    of1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f2 * f;
                                    }
                                    of1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i11;
                                i5 = 4;
                                i7 = 5;
                            } else {
                                throw c78.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw c78.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((of1Var.d << 3) + of1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = of1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (of1Var.f(16) != 0) {
                                throw c78.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = of1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = of1Var.f(i12);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = of1Var.f(5);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = of1Var.f(4);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = of1Var.f(i11) + 1;
                                        int f10 = of1Var.f(i10);
                                        if (f10 > 0) {
                                            of1Var.n(8);
                                        }
                                        int i23 = i21;
                                        int i24 = 0;
                                        for (int i25 = 1; i24 < (i25 << f10); i25 = 1) {
                                            of1Var.n(8);
                                            i24++;
                                        }
                                        i22++;
                                        i21 = i23;
                                        i11 = 3;
                                        i10 = 2;
                                    }
                                    of1Var.n(i10);
                                    int f11 = of1Var.f(4);
                                    int i26 = 0;
                                    int i27 = 0;
                                    for (int i28 = 0; i28 < f8; i28++) {
                                        i26 += iArr2[iArr[i28]];
                                        while (i27 < i26) {
                                            of1Var.n(f11);
                                            i27++;
                                        }
                                    }
                                } else {
                                    throw c78.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i29 = 8;
                                of1Var.n(8);
                                of1Var.n(16);
                                of1Var.n(16);
                                of1Var.n(6);
                                of1Var.n(8);
                                int f12 = of1Var.f(4) + 1;
                                int i30 = 0;
                                while (i30 < f12) {
                                    of1Var.n(i29);
                                    i30++;
                                    i29 = 8;
                                }
                            }
                            i18++;
                            i11 = 3;
                            i15 = 6;
                            i10 = 2;
                            i17 = 1;
                            i12 = 16;
                        }
                        int i31 = i15;
                        int f13 = of1Var.f(i31) + 1;
                        int i32 = 0;
                        while (i32 < f13) {
                            if (of1Var.f(16) <= 2) {
                                of1Var.n(24);
                                of1Var.n(24);
                                of1Var.n(24);
                                int f14 = of1Var.f(i31) + 1;
                                of1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i33 = 0; i33 < f14; i33++) {
                                    int f15 = of1Var.f(3);
                                    if (of1Var.e()) {
                                        i2 = of1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i33] = (i2 << 3) + f15;
                                }
                                for (int i34 = 0; i34 < f14; i34++) {
                                    for (int i35 = 0; i35 < 8; i35++) {
                                        if ((iArr3[i34] & (1 << i35)) != 0) {
                                            of1Var.n(8);
                                        }
                                    }
                                }
                                i32++;
                                i31 = 6;
                            } else {
                                throw c78.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = of1Var.f(i31) + 1;
                        for (int i36 = 0; i36 < f16; i36++) {
                            int f17 = of1Var.f(16);
                            if (f17 != 0) {
                                cdg.d("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (of1Var.e()) {
                                    i = of1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (of1Var.e()) {
                                    int f18 = of1Var.f(8) + 1;
                                    for (int i37 = 0; i37 < f18; i37++) {
                                        int i38 = s2 - 1;
                                        of1Var.n(j2i.a(i38));
                                        of1Var.n(j2i.a(i38));
                                    }
                                }
                                if (of1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i39 = 0; i39 < s2; i39++) {
                                            of1Var.n(4);
                                        }
                                    }
                                    for (int i40 = 0; i40 < i; i40++) {
                                        of1Var.n(8);
                                        of1Var.n(8);
                                        of1Var.n(8);
                                    }
                                } else {
                                    throw c78.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = of1Var.f(6) + 1;
                        zv5[] zv5VarArr = new zv5[f19];
                        for (int i41 = 0; i41 < f19; i41++) {
                            boolean e2 = of1Var.e();
                            of1Var.f(16);
                            of1Var.f(16);
                            of1Var.f(8);
                            zv5VarArr[i41] = new zv5((byte) 4, e2);
                        }
                        if (of1Var.e()) {
                            ewfVar = new ewf(rlfVar, qlfVar, bArr, zv5VarArr, false, (byte) 21);
                        } else {
                            throw c78.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        ewfVar = null;
        this.n = ewfVar;
        if (ewfVar == null) {
            return true;
        }
        rlf rlfVar2 = (rlf) ewfVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(rlfVar2.g);
        arrayList.add((byte[]) ewfVar.d);
        jm7 a = slf.a(dv5.r(((qlf) ewfVar.c).a));
        ct4 ct4Var = new ct4();
        ct4Var.r = sm7.n("audio/ogg");
        ct4Var.s = sm7.n("audio/vorbis");
        ct4Var.i = rlfVar2.d;
        ct4Var.j = rlfVar2.c;
        ct4Var.M = rlfVar2.a;
        ct4Var.O = rlfVar2.b;
        ct4Var.v = arrayList;
        ct4Var.l = a;
        ck9Var.b = new dt4(ct4Var);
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
