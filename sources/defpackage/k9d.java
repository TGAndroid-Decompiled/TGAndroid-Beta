package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class k9d extends tub {
    public zjd n;
    public int o;
    public boolean p;
    public l9d q;
    public it8 r;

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
        l9d l9dVar = this.q;
        if (l9dVar != null) {
            i = l9dVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(jd8 jd8Var) {
        int i;
        int i2 = 0;
        if ((jd8Var.a[0] & 1) == 1) {
            return -1L;
        }
        zjd zjdVar = this.n;
        zjdVar.getClass();
        byte b = jd8Var.a[0];
        l9d l9dVar = (l9d) zjdVar.b;
        q06[] q06VarArr = (q06[]) zjdVar.e;
        if (q06VarArr[(b >> 1) & (255 >>> (8 - cpf.a(q06VarArr.length - 1)))].b) {
            i = l9dVar.f;
        } else {
            i = l9dVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = jd8Var.a;
        int length = bArr.length;
        int i4 = jd8Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            jd8Var.L(copyOf.length, copyOf);
        } else {
            jd8Var.M(i4);
        }
        byte[] bArr2 = jd8Var.a;
        int i5 = jd8Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(jd8 jd8Var, long j, iga igaVar) {
        zjd zjdVar;
        int i;
        int i2;
        int i3;
        long j2;
        int i4;
        int i5;
        if (this.n != null) {
            ((ew4) igaVar.b).getClass();
            return false;
        }
        l9d l9dVar = this.q;
        int i6 = 4;
        if (l9dVar == null) {
            cpf.c(1, jd8Var, false);
            jd8Var.s();
            int A = jd8Var.A();
            int s = jd8Var.s();
            int o = jd8Var.o();
            if (o <= 0) {
                i4 = -1;
            } else {
                i4 = o;
            }
            int o2 = jd8Var.o();
            if (o2 <= 0) {
                i5 = -1;
            } else {
                i5 = o2;
            }
            jd8Var.o();
            int A2 = jd8Var.A();
            jd8Var.A();
            this.q = new l9d(A, s, i4, i5, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(jd8Var.a, jd8Var.c));
        } else {
            it8 it8Var = this.r;
            if (it8Var == null) {
                this.r = cpf.b(jd8Var, true, true);
            } else {
                int i7 = jd8Var.c;
                byte[] bArr = new byte[i7];
                System.arraycopy(jd8Var.a, 0, bArr, 0, i7);
                short s2 = l9dVar.a;
                int i8 = 5;
                cpf.c(5, jd8Var, false);
                int A3 = jd8Var.A() + 1;
                eg1 eg1Var = new eg1(jd8Var.a);
                int i9 = 3;
                eg1Var.n(jd8Var.b << 3);
                int i10 = 0;
                while (true) {
                    int i11 = 2;
                    int i12 = i9;
                    int i13 = 16;
                    if (i10 < A3) {
                        if (eg1Var.f(24) == 5653314) {
                            int f = eg1Var.f(16);
                            int f2 = eg1Var.f(24);
                            if (!eg1Var.e()) {
                                boolean e = eg1Var.e();
                                for (int i14 = 0; i14 < f2; i14++) {
                                    if (e) {
                                        if (eg1Var.e()) {
                                            eg1Var.n(i8);
                                        }
                                    } else {
                                        eg1Var.n(i8);
                                    }
                                }
                            } else {
                                eg1Var.n(i8);
                                for (int i15 = 0; i15 < f2; i15 += eg1Var.f(cpf.a(f2 - i15))) {
                                }
                            }
                            int f3 = eg1Var.f(i6);
                            if (f3 <= 2) {
                                if (f3 != 1 && f3 != 2) {
                                    i3 = A3;
                                } else {
                                    eg1Var.n(32);
                                    eg1Var.n(32);
                                    int f4 = eg1Var.f(i6) + 1;
                                    eg1Var.n(1);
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
                                    eg1Var.n((int) (j2 * f4));
                                }
                                i10++;
                                i9 = i12;
                                A3 = i3;
                                i6 = 4;
                                i8 = 5;
                            } else {
                                throw md8.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw md8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((eg1Var.d << 3) + eg1Var.e), null);
                        }
                    } else {
                        int i16 = 6;
                        int f5 = eg1Var.f(6) + 1;
                        for (int i17 = 0; i17 < f5; i17++) {
                            if (eg1Var.f(16) != 0) {
                                throw md8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i18 = 1;
                        int f6 = eg1Var.f(6) + 1;
                        int i19 = 0;
                        while (i19 < f6) {
                            int f7 = eg1Var.f(i13);
                            if (f7 != 0) {
                                if (f7 == i18) {
                                    int f8 = eg1Var.f(5);
                                    int[] iArr = new int[f8];
                                    int i20 = -1;
                                    for (int i21 = 0; i21 < f8; i21++) {
                                        int f9 = eg1Var.f(4);
                                        iArr[i21] = f9;
                                        if (f9 > i20) {
                                            i20 = f9;
                                        }
                                    }
                                    int i22 = i20 + 1;
                                    int[] iArr2 = new int[i22];
                                    int i23 = 0;
                                    while (i23 < i22) {
                                        iArr2[i23] = eg1Var.f(i12) + 1;
                                        int f10 = eg1Var.f(i11);
                                        if (f10 > 0) {
                                            eg1Var.n(8);
                                        }
                                        int i24 = i22;
                                        int i25 = 0;
                                        for (int i26 = 1; i25 < (i26 << f10); i26 = 1) {
                                            eg1Var.n(8);
                                            i25++;
                                        }
                                        i23++;
                                        i22 = i24;
                                        i12 = 3;
                                        i11 = 2;
                                    }
                                    eg1Var.n(i11);
                                    int f11 = eg1Var.f(4);
                                    int i27 = 0;
                                    int i28 = 0;
                                    for (int i29 = 0; i29 < f8; i29++) {
                                        i27 += iArr2[iArr[i29]];
                                        while (i28 < i27) {
                                            eg1Var.n(f11);
                                            i28++;
                                        }
                                    }
                                } else {
                                    throw md8.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i30 = 8;
                                eg1Var.n(8);
                                eg1Var.n(16);
                                eg1Var.n(16);
                                eg1Var.n(6);
                                eg1Var.n(8);
                                int f12 = eg1Var.f(4) + 1;
                                int i31 = 0;
                                while (i31 < f12) {
                                    eg1Var.n(i30);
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
                        int f13 = eg1Var.f(i32) + 1;
                        int i33 = 0;
                        while (i33 < f13) {
                            if (eg1Var.f(16) <= 2) {
                                eg1Var.n(24);
                                eg1Var.n(24);
                                eg1Var.n(24);
                                int f14 = eg1Var.f(i32) + 1;
                                eg1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i34 = 0; i34 < f14; i34++) {
                                    int f15 = eg1Var.f(3);
                                    if (eg1Var.e()) {
                                        i2 = eg1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i34] = (i2 << 3) + f15;
                                }
                                for (int i35 = 0; i35 < f14; i35++) {
                                    for (int i36 = 0; i36 < 8; i36++) {
                                        if ((iArr3[i35] & (1 << i36)) != 0) {
                                            eg1Var.n(8);
                                        }
                                    }
                                }
                                i33++;
                                i32 = 6;
                            } else {
                                throw md8.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = eg1Var.f(i32) + 1;
                        for (int i37 = 0; i37 < f16; i37++) {
                            int f17 = eg1Var.f(16);
                            if (f17 != 0) {
                                v0e.d("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (eg1Var.e()) {
                                    i = eg1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (eg1Var.e()) {
                                    int f18 = eg1Var.f(8) + 1;
                                    for (int i38 = 0; i38 < f18; i38++) {
                                        int i39 = s2 - 1;
                                        eg1Var.n(cpf.a(i39));
                                        eg1Var.n(cpf.a(i39));
                                    }
                                }
                                if (eg1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i40 = 0; i40 < s2; i40++) {
                                            eg1Var.n(4);
                                        }
                                    }
                                    for (int i41 = 0; i41 < i; i41++) {
                                        eg1Var.n(8);
                                        eg1Var.n(8);
                                        eg1Var.n(8);
                                    }
                                } else {
                                    throw md8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = eg1Var.f(6) + 1;
                        q06[] q06VarArr = new q06[f19];
                        for (int i42 = 0; i42 < f19; i42++) {
                            boolean e2 = eg1Var.e();
                            eg1Var.f(16);
                            eg1Var.f(16);
                            eg1Var.f(8);
                            q06VarArr[i42] = new q06((byte) 4, e2);
                        }
                        if (eg1Var.e()) {
                            zjdVar = new zjd(l9dVar, it8Var, bArr, q06VarArr, (byte) 19);
                        } else {
                            throw md8.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        zjdVar = null;
        this.n = zjdVar;
        if (zjdVar == null) {
            return true;
        }
        l9d l9dVar2 = (l9d) zjdVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(l9dVar2.g);
        arrayList.add((byte[]) zjdVar.d);
        es7 a = m9d.a(uz5.r((String[]) ((it8) zjdVar.c).b));
        dw4 dw4Var = new dw4();
        dw4Var.r = ns7.n("audio/ogg");
        dw4Var.s = ns7.n("audio/vorbis");
        dw4Var.i = l9dVar2.d;
        dw4Var.j = l9dVar2.c;
        dw4Var.M = l9dVar2.a;
        dw4Var.O = l9dVar2.b;
        dw4Var.v = arrayList;
        dw4Var.l = a;
        igaVar.b = new ew4(dw4Var);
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
