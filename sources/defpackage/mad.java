package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class mad extends wvb {
    public fld n;
    public int o;
    public boolean p;
    public nad q;
    public dv8 r;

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
        nad nadVar = this.q;
        if (nadVar != null) {
            i = nadVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(yd8 yd8Var) {
        int i;
        int i2 = 0;
        if ((yd8Var.a[0] & 1) == 1) {
            return -1L;
        }
        fld fldVar = this.n;
        fldVar.getClass();
        byte b = yd8Var.a[0];
        nad nadVar = (nad) fldVar.b;
        t16[] t16VarArr = (t16[]) fldVar.e;
        if (t16VarArr[(b >> 1) & (255 >>> (8 - iqf.a(t16VarArr.length - 1)))].b) {
            i = nadVar.f;
        } else {
            i = nadVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = yd8Var.a;
        int length = bArr.length;
        int i4 = yd8Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            yd8Var.L(copyOf.length, copyOf);
        } else {
            yd8Var.M(i4);
        }
        byte[] bArr2 = yd8Var.a;
        int i5 = yd8Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(yd8 yd8Var, long j, t7b t7bVar) {
        fld fldVar;
        int i;
        int i2;
        int i3;
        long j2;
        int i4;
        int i5;
        if (this.n != null) {
            ((gx4) t7bVar.b).getClass();
            return false;
        }
        nad nadVar = this.q;
        int i6 = 4;
        if (nadVar == null) {
            iqf.c(1, yd8Var, false);
            yd8Var.s();
            int A = yd8Var.A();
            int s = yd8Var.s();
            int o = yd8Var.o();
            if (o <= 0) {
                i4 = -1;
            } else {
                i4 = o;
            }
            int o2 = yd8Var.o();
            if (o2 <= 0) {
                i5 = -1;
            } else {
                i5 = o2;
            }
            yd8Var.o();
            int A2 = yd8Var.A();
            yd8Var.A();
            this.q = new nad(A, s, i4, i5, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(yd8Var.a, yd8Var.c));
        } else {
            dv8 dv8Var = this.r;
            if (dv8Var == null) {
                this.r = iqf.b(yd8Var, true, true);
            } else {
                int i7 = yd8Var.c;
                byte[] bArr = new byte[i7];
                System.arraycopy(yd8Var.a, 0, bArr, 0, i7);
                short s2 = nadVar.a;
                int i8 = 5;
                iqf.c(5, yd8Var, false);
                int A3 = yd8Var.A() + 1;
                bh1 bh1Var = new bh1(yd8Var.a);
                int i9 = 3;
                bh1Var.n(yd8Var.b << 3);
                int i10 = 0;
                while (true) {
                    int i11 = 2;
                    int i12 = i9;
                    int i13 = 16;
                    if (i10 < A3) {
                        if (bh1Var.f(24) == 5653314) {
                            int f = bh1Var.f(16);
                            int f2 = bh1Var.f(24);
                            if (!bh1Var.e()) {
                                boolean e = bh1Var.e();
                                for (int i14 = 0; i14 < f2; i14++) {
                                    if (e) {
                                        if (bh1Var.e()) {
                                            bh1Var.n(i8);
                                        }
                                    } else {
                                        bh1Var.n(i8);
                                    }
                                }
                            } else {
                                bh1Var.n(i8);
                                for (int i15 = 0; i15 < f2; i15 += bh1Var.f(iqf.a(f2 - i15))) {
                                }
                            }
                            int f3 = bh1Var.f(i6);
                            if (f3 <= 2) {
                                if (f3 != 1 && f3 != 2) {
                                    i3 = A3;
                                } else {
                                    bh1Var.n(32);
                                    bh1Var.n(32);
                                    int f4 = bh1Var.f(i6) + 1;
                                    bh1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            i3 = A3;
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            i3 = A3;
                                            j2 = 0;
                                        }
                                    } else {
                                        i3 = A3;
                                        j2 = f2 * f;
                                    }
                                    bh1Var.n((int) (j2 * f4));
                                }
                                i10++;
                                i9 = i12;
                                A3 = i3;
                                i6 = 4;
                                i8 = 5;
                            } else {
                                throw be8.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw be8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((bh1Var.d << 3) + bh1Var.e), null);
                        }
                    } else {
                        int i16 = 6;
                        int f5 = bh1Var.f(6) + 1;
                        for (int i17 = 0; i17 < f5; i17++) {
                            if (bh1Var.f(16) != 0) {
                                throw be8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i18 = 1;
                        int f6 = bh1Var.f(6) + 1;
                        int i19 = 0;
                        while (i19 < f6) {
                            int f7 = bh1Var.f(i13);
                            if (f7 != 0) {
                                if (f7 == i18) {
                                    int f8 = bh1Var.f(5);
                                    int[] iArr = new int[f8];
                                    int i20 = -1;
                                    for (int i21 = 0; i21 < f8; i21++) {
                                        int f9 = bh1Var.f(4);
                                        iArr[i21] = f9;
                                        if (f9 > i20) {
                                            i20 = f9;
                                        }
                                    }
                                    int i22 = i20 + 1;
                                    int[] iArr2 = new int[i22];
                                    int i23 = 0;
                                    while (i23 < i22) {
                                        iArr2[i23] = bh1Var.f(i12) + 1;
                                        int f10 = bh1Var.f(i11);
                                        if (f10 > 0) {
                                            bh1Var.n(8);
                                        }
                                        int i24 = i22;
                                        int i25 = 0;
                                        for (int i26 = 1; i25 < (i26 << f10); i26 = 1) {
                                            bh1Var.n(8);
                                            i25++;
                                        }
                                        i23++;
                                        i22 = i24;
                                        i12 = 3;
                                        i11 = 2;
                                    }
                                    bh1Var.n(i11);
                                    int f11 = bh1Var.f(4);
                                    int i27 = 0;
                                    int i28 = 0;
                                    for (int i29 = 0; i29 < f8; i29++) {
                                        i27 += iArr2[iArr[i29]];
                                        while (i28 < i27) {
                                            bh1Var.n(f11);
                                            i28++;
                                        }
                                    }
                                } else {
                                    throw be8.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i30 = 8;
                                bh1Var.n(8);
                                bh1Var.n(16);
                                bh1Var.n(16);
                                bh1Var.n(6);
                                bh1Var.n(8);
                                int f12 = bh1Var.f(4) + 1;
                                int i31 = 0;
                                while (i31 < f12) {
                                    bh1Var.n(i30);
                                    i31++;
                                    i30 = 8;
                                }
                            }
                            i19++;
                            i12 = 3;
                            i16 = 6;
                            i11 = 2;
                            i18 = 1;
                            i13 = 16;
                        }
                        int i32 = i16;
                        int f13 = bh1Var.f(i32) + 1;
                        int i33 = 0;
                        while (i33 < f13) {
                            if (bh1Var.f(16) <= 2) {
                                bh1Var.n(24);
                                bh1Var.n(24);
                                bh1Var.n(24);
                                int f14 = bh1Var.f(i32) + 1;
                                bh1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i34 = 0; i34 < f14; i34++) {
                                    int f15 = bh1Var.f(3);
                                    if (bh1Var.e()) {
                                        i2 = bh1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i34] = (i2 << 3) + f15;
                                }
                                for (int i35 = 0; i35 < f14; i35++) {
                                    for (int i36 = 0; i36 < 8; i36++) {
                                        if ((iArr3[i35] & (1 << i36)) != 0) {
                                            bh1Var.n(8);
                                        }
                                    }
                                }
                                i33++;
                                i32 = 6;
                            } else {
                                throw be8.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = bh1Var.f(i32) + 1;
                        for (int i37 = 0; i37 < f16; i37++) {
                            int f17 = bh1Var.f(16);
                            if (f17 != 0) {
                                b2e.d("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (bh1Var.e()) {
                                    i = bh1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (bh1Var.e()) {
                                    int f18 = bh1Var.f(8) + 1;
                                    for (int i38 = 0; i38 < f18; i38++) {
                                        int i39 = s2 - 1;
                                        bh1Var.n(iqf.a(i39));
                                        bh1Var.n(iqf.a(i39));
                                    }
                                }
                                if (bh1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i40 = 0; i40 < s2; i40++) {
                                            bh1Var.n(4);
                                        }
                                    }
                                    for (int i41 = 0; i41 < i; i41++) {
                                        bh1Var.n(8);
                                        bh1Var.n(8);
                                        bh1Var.n(8);
                                    }
                                } else {
                                    throw be8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = bh1Var.f(6) + 1;
                        t16[] t16VarArr = new t16[f19];
                        for (int i42 = 0; i42 < f19; i42++) {
                            boolean e2 = bh1Var.e();
                            bh1Var.f(16);
                            bh1Var.f(16);
                            bh1Var.f(8);
                            t16VarArr[i42] = new t16((byte) 4, e2);
                        }
                        if (bh1Var.e()) {
                            fldVar = new fld(nadVar, dv8Var, bArr, t16VarArr, (byte) 19);
                        } else {
                            throw be8.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        fldVar = null;
        this.n = fldVar;
        if (fldVar == null) {
            return true;
        }
        nad nadVar2 = (nad) fldVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(nadVar2.g);
        arrayList.add((byte[]) fldVar.d);
        ct7 a = oad.a(x06.r((String[]) ((dv8) fldVar.c).b));
        fx4 fx4Var = new fx4();
        fx4Var.r = lt7.n("audio/ogg");
        fx4Var.s = lt7.n("audio/vorbis");
        fx4Var.i = nadVar2.d;
        fx4Var.j = nadVar2.c;
        fx4Var.M = nadVar2.a;
        fx4Var.O = nadVar2.b;
        fx4Var.v = arrayList;
        fx4Var.l = a;
        t7bVar.b = new gx4(fx4Var);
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
