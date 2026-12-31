package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class mxf extends lfb {
    public sca n;
    public int o;
    public boolean p;
    public oxf q;
    public nxf r;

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
        oxf oxfVar = this.q;
        if (oxfVar != null) {
            i = oxfVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(h48 h48Var) {
        int i;
        int i2 = 0;
        if ((h48Var.a[0] & 1) == 1) {
            return -1L;
        }
        sca scaVar = this.n;
        scaVar.getClass();
        byte b = h48Var.a[0];
        oxf oxfVar = (oxf) scaVar.b;
        rs5[] rs5VarArr = (rs5[]) scaVar.e;
        if (rs5VarArr[(b >> 1) & (255 >>> (8 - tei.a(rs5VarArr.length - 1)))].b) {
            i = oxfVar.f;
        } else {
            i = oxfVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = h48Var.a;
        int length = bArr.length;
        int i4 = h48Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            h48Var.L(copyOf.length, copyOf);
        } else {
            h48Var.M(i4);
        }
        byte[] bArr2 = h48Var.a;
        int i5 = h48Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(h48 h48Var, long j, xc9 xc9Var) {
        sca scaVar;
        int i;
        int i2;
        int i3;
        long j2;
        int i4;
        int i5;
        if (this.n != null) {
            ((qq4) xc9Var.b).getClass();
            return false;
        }
        oxf oxfVar = this.q;
        int i6 = 4;
        if (oxfVar == null) {
            tei.c(1, h48Var, false);
            h48Var.s();
            int A = h48Var.A();
            int s = h48Var.s();
            int o = h48Var.o();
            if (o <= 0) {
                i4 = -1;
            } else {
                i4 = o;
            }
            int o2 = h48Var.o();
            if (o2 <= 0) {
                i5 = -1;
            } else {
                i5 = o2;
            }
            h48Var.o();
            int A2 = h48Var.A();
            h48Var.A();
            this.q = new oxf(A, s, i4, i5, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(h48Var.a, h48Var.c));
        } else {
            nxf nxfVar = this.r;
            if (nxfVar == null) {
                this.r = tei.b(h48Var, true, true);
            } else {
                int i7 = h48Var.c;
                byte[] bArr = new byte[i7];
                System.arraycopy(h48Var.a, 0, bArr, 0, i7);
                short s2 = oxfVar.a;
                int i8 = 5;
                tei.c(5, h48Var, false);
                int A3 = h48Var.A() + 1;
                af1 af1Var = new af1(h48Var.a);
                int i9 = 3;
                af1Var.n(h48Var.b << 3);
                int i10 = 0;
                while (true) {
                    int i11 = 2;
                    int i12 = i9;
                    int i13 = 16;
                    if (i10 < A3) {
                        if (af1Var.f(24) == 5653314) {
                            int f = af1Var.f(16);
                            int f2 = af1Var.f(24);
                            if (!af1Var.e()) {
                                boolean e = af1Var.e();
                                for (int i14 = 0; i14 < f2; i14++) {
                                    if (e) {
                                        if (af1Var.e()) {
                                            af1Var.n(i8);
                                        }
                                    } else {
                                        af1Var.n(i8);
                                    }
                                }
                            } else {
                                af1Var.n(i8);
                                for (int i15 = 0; i15 < f2; i15 += af1Var.f(tei.a(f2 - i15))) {
                                }
                            }
                            int f3 = af1Var.f(i6);
                            if (f3 <= 2) {
                                if (f3 != 1 && f3 != 2) {
                                    i3 = A3;
                                } else {
                                    af1Var.n(32);
                                    af1Var.n(32);
                                    int f4 = af1Var.f(i6) + 1;
                                    af1Var.n(1);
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
                                    af1Var.n((int) (j2 * f4));
                                }
                                i10++;
                                i9 = i12;
                                A3 = i3;
                                i6 = 4;
                                i8 = 5;
                            } else {
                                throw k48.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw k48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((af1Var.d << 3) + af1Var.e), null);
                        }
                    } else {
                        int i16 = 6;
                        int f5 = af1Var.f(6) + 1;
                        for (int i17 = 0; i17 < f5; i17++) {
                            if (af1Var.f(16) != 0) {
                                throw k48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i18 = 1;
                        int f6 = af1Var.f(6) + 1;
                        int i19 = 0;
                        while (i19 < f6) {
                            int f7 = af1Var.f(i13);
                            if (f7 != 0) {
                                if (f7 == i18) {
                                    int f8 = af1Var.f(5);
                                    int[] iArr = new int[f8];
                                    int i20 = -1;
                                    for (int i21 = 0; i21 < f8; i21++) {
                                        int f9 = af1Var.f(4);
                                        iArr[i21] = f9;
                                        if (f9 > i20) {
                                            i20 = f9;
                                        }
                                    }
                                    int i22 = i20 + 1;
                                    int[] iArr2 = new int[i22];
                                    int i23 = 0;
                                    while (i23 < i22) {
                                        iArr2[i23] = af1Var.f(i12) + 1;
                                        int f10 = af1Var.f(i11);
                                        if (f10 > 0) {
                                            af1Var.n(8);
                                        }
                                        int i24 = i22;
                                        int i25 = 0;
                                        for (int i26 = 1; i25 < (i26 << f10); i26 = 1) {
                                            af1Var.n(8);
                                            i25++;
                                        }
                                        i23++;
                                        i22 = i24;
                                        i12 = 3;
                                        i11 = 2;
                                    }
                                    af1Var.n(i11);
                                    int f11 = af1Var.f(4);
                                    int i27 = 0;
                                    int i28 = 0;
                                    for (int i29 = 0; i29 < f8; i29++) {
                                        i27 += iArr2[iArr[i29]];
                                        while (i28 < i27) {
                                            af1Var.n(f11);
                                            i28++;
                                        }
                                    }
                                } else {
                                    throw k48.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i30 = 8;
                                af1Var.n(8);
                                af1Var.n(16);
                                af1Var.n(16);
                                af1Var.n(6);
                                af1Var.n(8);
                                int f12 = af1Var.f(4) + 1;
                                int i31 = 0;
                                while (i31 < f12) {
                                    af1Var.n(i30);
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
                        int f13 = af1Var.f(i32) + 1;
                        int i33 = 0;
                        while (i33 < f13) {
                            if (af1Var.f(16) <= 2) {
                                af1Var.n(24);
                                af1Var.n(24);
                                af1Var.n(24);
                                int f14 = af1Var.f(i32) + 1;
                                af1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i34 = 0; i34 < f14; i34++) {
                                    int f15 = af1Var.f(3);
                                    if (af1Var.e()) {
                                        i2 = af1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i34] = (i2 << 3) + f15;
                                }
                                for (int i35 = 0; i35 < f14; i35++) {
                                    for (int i36 = 0; i36 < 8; i36++) {
                                        if ((iArr3[i35] & (1 << i36)) != 0) {
                                            af1Var.n(8);
                                        }
                                    }
                                }
                                i33++;
                                i32 = 6;
                            } else {
                                throw k48.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = af1Var.f(i32) + 1;
                        for (int i37 = 0; i37 < f16; i37++) {
                            int f17 = af1Var.f(16);
                            if (f17 != 0) {
                                log.d("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (af1Var.e()) {
                                    i = af1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (af1Var.e()) {
                                    int f18 = af1Var.f(8) + 1;
                                    for (int i38 = 0; i38 < f18; i38++) {
                                        int i39 = s2 - 1;
                                        af1Var.n(tei.a(i39));
                                        af1Var.n(tei.a(i39));
                                    }
                                }
                                if (af1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i40 = 0; i40 < s2; i40++) {
                                            af1Var.n(4);
                                        }
                                    }
                                    for (int i41 = 0; i41 < i; i41++) {
                                        af1Var.n(8);
                                        af1Var.n(8);
                                        af1Var.n(8);
                                    }
                                } else {
                                    throw k48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = af1Var.f(6) + 1;
                        rs5[] rs5VarArr = new rs5[f19];
                        for (int i42 = 0; i42 < f19; i42++) {
                            boolean e2 = af1Var.e();
                            af1Var.f(16);
                            af1Var.f(16);
                            af1Var.f(8);
                            rs5VarArr[i42] = new rs5((byte) 4, e2);
                        }
                        if (af1Var.e()) {
                            scaVar = new sca(oxfVar, nxfVar, bArr, rs5VarArr, (byte) 22);
                        } else {
                            throw k48.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        scaVar = null;
        this.n = scaVar;
        if (scaVar == null) {
            return true;
        }
        oxf oxfVar2 = (oxf) scaVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(oxfVar2.g);
        arrayList.add((byte[]) scaVar.d);
        ij7 a = pxf.a(vr5.r(((nxf) scaVar.c).a));
        pq4 pq4Var = new pq4();
        pq4Var.r = rj7.n("audio/ogg");
        pq4Var.s = rj7.n("audio/vorbis");
        pq4Var.i = oxfVar2.d;
        pq4Var.j = oxfVar2.c;
        pq4Var.M = oxfVar2.a;
        pq4Var.O = oxfVar2.b;
        pq4Var.v = arrayList;
        pq4Var.l = a;
        xc9Var.b = new qq4(pq4Var);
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
