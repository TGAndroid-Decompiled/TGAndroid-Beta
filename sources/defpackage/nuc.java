package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class nuc extends qib {
    public gea n;
    public int o;
    public boolean p;
    public ouc q;
    public fw8 r;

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
        ouc oucVar = this.q;
        if (oucVar != null) {
            i = oucVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(c38 c38Var) {
        int i;
        int i2 = 0;
        if ((c38Var.a[0] & 1) == 1) {
            return -1L;
        }
        gea geaVar = this.n;
        geaVar.getClass();
        byte b = c38Var.a[0];
        ouc oucVar = (ouc) geaVar.a;
        ct5[] ct5VarArr = (ct5[]) geaVar.d;
        if (ct5VarArr[(b >> 1) & (255 >>> (8 - o9f.a(ct5VarArr.length - 1)))].b) {
            i = oucVar.f;
        } else {
            i = oucVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = c38Var.a;
        int length = bArr.length;
        int i4 = c38Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            c38Var.L(copyOf.length, copyOf);
        } else {
            c38Var.M(i4);
        }
        byte[] bArr2 = c38Var.a;
        int i5 = c38Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(c38 c38Var, long j, pib pibVar) {
        gea geaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((cr4) pibVar.b).getClass();
            return false;
        }
        ouc oucVar = this.q;
        int i5 = 4;
        if (oucVar == null) {
            o9f.c(1, c38Var, false);
            c38Var.s();
            int A = c38Var.A();
            int s = c38Var.s();
            int o = c38Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = c38Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            c38Var.o();
            int A2 = c38Var.A();
            c38Var.A();
            this.q = new ouc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(c38Var.a, c38Var.c));
        } else {
            fw8 fw8Var = this.r;
            if (fw8Var == null) {
                this.r = o9f.b(c38Var, true, true);
            } else {
                int i6 = c38Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(c38Var.a, 0, bArr, 0, i6);
                short s2 = oucVar.a;
                int i7 = 5;
                o9f.c(5, c38Var, false);
                int A3 = c38Var.A() + 1;
                ze1 ze1Var = new ze1(c38Var.a);
                int i8 = 3;
                ze1Var.n(c38Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (ze1Var.f(24) == 5653314) {
                            int f = ze1Var.f(16);
                            int f2 = ze1Var.f(24);
                            if (!ze1Var.e()) {
                                boolean e = ze1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (ze1Var.e()) {
                                            ze1Var.n(5);
                                        }
                                    } else {
                                        ze1Var.n(5);
                                    }
                                }
                            } else {
                                ze1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += ze1Var.f(o9f.a(f2 - i14))) {
                                }
                            }
                            int f3 = ze1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    ze1Var.n(32);
                                    ze1Var.n(32);
                                    int f4 = ze1Var.f(4) + 1;
                                    ze1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    ze1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw f38.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw f38.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ze1Var.d << 3) + ze1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = ze1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (ze1Var.f(16) != 0) {
                                throw f38.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = ze1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = ze1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = ze1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = ze1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = ze1Var.f(i12) + 1;
                                        int f10 = ze1Var.f(i10);
                                        if (f10 > 0) {
                                            ze1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            ze1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    ze1Var.n(i10);
                                    int f11 = ze1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            ze1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw f38.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                ze1Var.n(8);
                                ze1Var.n(16);
                                ze1Var.n(16);
                                ze1Var.n(6);
                                ze1Var.n(8);
                                int f12 = ze1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    ze1Var.n(i28);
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
                        int f13 = ze1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (ze1Var.f(16) <= 2) {
                                ze1Var.n(24);
                                ze1Var.n(24);
                                ze1Var.n(24);
                                int f14 = ze1Var.f(i15) + 1;
                                ze1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = ze1Var.f(3);
                                    if (ze1Var.e()) {
                                        i2 = ze1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            ze1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw f38.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = ze1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = ze1Var.f(16);
                            if (f17 != 0) {
                                amd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (ze1Var.e()) {
                                    i = ze1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (ze1Var.e()) {
                                    int f18 = ze1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        ze1Var.n(o9f.a(i36));
                                        ze1Var.n(o9f.a(i36));
                                    }
                                }
                                if (ze1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            ze1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        ze1Var.n(8);
                                        ze1Var.n(8);
                                        ze1Var.n(8);
                                    }
                                } else {
                                    throw f38.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = ze1Var.f(6) + 1;
                        ct5[] ct5VarArr = new ct5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = ze1Var.e();
                            ze1Var.f(16);
                            ze1Var.f(16);
                            ze1Var.f(8);
                            ct5VarArr[i39] = new ct5((byte) 4, e2);
                        }
                        if (ze1Var.e()) {
                            geaVar = new gea(oucVar, fw8Var, bArr, ct5VarArr);
                        } else {
                            throw f38.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        geaVar = null;
        this.n = geaVar;
        if (geaVar == null) {
            return true;
        }
        ouc oucVar2 = (ouc) geaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oucVar2.g);
        arrayList.add((byte[]) geaVar.c);
        zj7 a = puc.a(is5.r((String[]) ((fw8) geaVar.b).b));
        br4 br4Var = new br4();
        br4Var.r = ik7.n("audio/ogg");
        br4Var.s = ik7.n("audio/vorbis");
        br4Var.i = oucVar2.d;
        br4Var.j = oucVar2.c;
        br4Var.M = oucVar2.a;
        br4Var.O = oucVar2.b;
        br4Var.v = arrayList;
        br4Var.l = a;
        pibVar.b = new cr4(br4Var);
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
