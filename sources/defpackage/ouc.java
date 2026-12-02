package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class ouc extends rib {
    public hea n;
    public int o;
    public boolean p;
    public puc q;
    public gw8 r;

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
        puc pucVar = this.q;
        if (pucVar != null) {
            i = pucVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(d38 d38Var) {
        int i;
        int i2 = 0;
        if ((d38Var.a[0] & 1) == 1) {
            return -1L;
        }
        hea heaVar = this.n;
        heaVar.getClass();
        byte b = d38Var.a[0];
        puc pucVar = (puc) heaVar.a;
        dt5[] dt5VarArr = (dt5[]) heaVar.d;
        if (dt5VarArr[(b >> 1) & (255 >>> (8 - p9f.a(dt5VarArr.length - 1)))].b) {
            i = pucVar.f;
        } else {
            i = pucVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = d38Var.a;
        int length = bArr.length;
        int i4 = d38Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            d38Var.L(copyOf.length, copyOf);
        } else {
            d38Var.M(i4);
        }
        byte[] bArr2 = d38Var.a;
        int i5 = d38Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(d38 d38Var, long j, qib qibVar) {
        hea heaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((dr4) qibVar.b).getClass();
            return false;
        }
        puc pucVar = this.q;
        int i5 = 4;
        if (pucVar == null) {
            p9f.c(1, d38Var, false);
            d38Var.s();
            int A = d38Var.A();
            int s = d38Var.s();
            int o = d38Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = d38Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            d38Var.o();
            int A2 = d38Var.A();
            d38Var.A();
            this.q = new puc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(d38Var.a, d38Var.c));
        } else {
            gw8 gw8Var = this.r;
            if (gw8Var == null) {
                this.r = p9f.b(d38Var, true, true);
            } else {
                int i6 = d38Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(d38Var.a, 0, bArr, 0, i6);
                short s2 = pucVar.a;
                int i7 = 5;
                p9f.c(5, d38Var, false);
                int A3 = d38Var.A() + 1;
                ze1 ze1Var = new ze1(d38Var.a);
                int i8 = 3;
                ze1Var.n(d38Var.b << 3);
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
                                for (int i14 = 0; i14 < f2; i14 += ze1Var.f(p9f.a(f2 - i14))) {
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
                                throw g38.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw g38.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ze1Var.d << 3) + ze1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = ze1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (ze1Var.f(16) != 0) {
                                throw g38.a("placeholder of time domain transforms not zeroed out", null);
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
                                    throw g38.a("floor type greater than 1 not decodable: " + f7, null);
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
                                throw g38.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = ze1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = ze1Var.f(16);
                            if (f17 != 0) {
                                bmd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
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
                                        ze1Var.n(p9f.a(i36));
                                        ze1Var.n(p9f.a(i36));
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
                                    throw g38.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = ze1Var.f(6) + 1;
                        dt5[] dt5VarArr = new dt5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = ze1Var.e();
                            ze1Var.f(16);
                            ze1Var.f(16);
                            ze1Var.f(8);
                            dt5VarArr[i39] = new dt5((byte) 4, e2);
                        }
                        if (ze1Var.e()) {
                            heaVar = new hea(pucVar, gw8Var, bArr, dt5VarArr);
                        } else {
                            throw g38.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        heaVar = null;
        this.n = heaVar;
        if (heaVar == null) {
            return true;
        }
        puc pucVar2 = (puc) heaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(pucVar2.g);
        arrayList.add((byte[]) heaVar.c);
        ak7 a = quc.a(js5.r((String[]) ((gw8) heaVar.b).b));
        cr4 cr4Var = new cr4();
        cr4Var.r = jk7.n("audio/ogg");
        cr4Var.s = jk7.n("audio/vorbis");
        cr4Var.i = pucVar2.d;
        cr4Var.j = pucVar2.c;
        cr4Var.M = pucVar2.a;
        cr4Var.O = pucVar2.b;
        cr4Var.v = arrayList;
        cr4Var.l = a;
        qibVar.b = new dr4(cr4Var);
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
