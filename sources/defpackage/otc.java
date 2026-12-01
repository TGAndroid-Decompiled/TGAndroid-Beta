package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class otc extends uhb {
    public oda n;
    public int o;
    public boolean p;
    public ptc q;
    public xb9 r;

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
        ptc ptcVar = this.q;
        if (ptcVar != null) {
            i = ptcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(j28 j28Var) {
        int i;
        int i2 = 0;
        if ((j28Var.a[0] & 1) == 1) {
            return -1L;
        }
        oda odaVar = this.n;
        odaVar.getClass();
        byte b = j28Var.a[0];
        ptc ptcVar = (ptc) odaVar.a;
        is5[] is5VarArr = (is5[]) odaVar.d;
        if (is5VarArr[(b >> 1) & (255 >>> (8 - l8f.a(is5VarArr.length - 1)))].b) {
            i = ptcVar.f;
        } else {
            i = ptcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = j28Var.a;
        int length = bArr.length;
        int i4 = j28Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            j28Var.L(copyOf.length, copyOf);
        } else {
            j28Var.M(i4);
        }
        byte[] bArr2 = j28Var.a;
        int i5 = j28Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(j28 j28Var, long j, thb thbVar) {
        oda odaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((jq4) thbVar.b).getClass();
            return false;
        }
        ptc ptcVar = this.q;
        int i5 = 4;
        if (ptcVar == null) {
            l8f.c(1, j28Var, false);
            j28Var.s();
            int A = j28Var.A();
            int s = j28Var.s();
            int o = j28Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = j28Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            j28Var.o();
            int A2 = j28Var.A();
            j28Var.A();
            this.q = new ptc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(j28Var.a, j28Var.c));
        } else {
            xb9 xb9Var = this.r;
            if (xb9Var == null) {
                this.r = l8f.b(j28Var, true, true);
            } else {
                int i6 = j28Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(j28Var.a, 0, bArr, 0, i6);
                short s2 = ptcVar.a;
                int i7 = 5;
                l8f.c(5, j28Var, false);
                int A3 = j28Var.A() + 1;
                ne1 ne1Var = new ne1(j28Var.a);
                int i8 = 3;
                ne1Var.n(j28Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (ne1Var.f(24) == 5653314) {
                            int f = ne1Var.f(16);
                            int f2 = ne1Var.f(24);
                            if (!ne1Var.e()) {
                                boolean e = ne1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (ne1Var.e()) {
                                            ne1Var.n(5);
                                        }
                                    } else {
                                        ne1Var.n(5);
                                    }
                                }
                            } else {
                                ne1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += ne1Var.f(l8f.a(f2 - i14))) {
                                }
                            }
                            int f3 = ne1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    ne1Var.n(32);
                                    ne1Var.n(32);
                                    int f4 = ne1Var.f(4) + 1;
                                    ne1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    ne1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw m28.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw m28.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ne1Var.d << 3) + ne1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = ne1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (ne1Var.f(16) != 0) {
                                throw m28.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = ne1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = ne1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = ne1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = ne1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = ne1Var.f(i12) + 1;
                                        int f10 = ne1Var.f(i10);
                                        if (f10 > 0) {
                                            ne1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            ne1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    ne1Var.n(i10);
                                    int f11 = ne1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            ne1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw m28.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                ne1Var.n(8);
                                ne1Var.n(16);
                                ne1Var.n(16);
                                ne1Var.n(6);
                                ne1Var.n(8);
                                int f12 = ne1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    ne1Var.n(i28);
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
                        int f13 = ne1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (ne1Var.f(16) <= 2) {
                                ne1Var.n(24);
                                ne1Var.n(24);
                                ne1Var.n(24);
                                int f14 = ne1Var.f(i15) + 1;
                                ne1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = ne1Var.f(3);
                                    if (ne1Var.e()) {
                                        i2 = ne1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            ne1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw m28.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = ne1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = ne1Var.f(16);
                            if (f17 != 0) {
                                xkd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (ne1Var.e()) {
                                    i = ne1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (ne1Var.e()) {
                                    int f18 = ne1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        ne1Var.n(l8f.a(i36));
                                        ne1Var.n(l8f.a(i36));
                                    }
                                }
                                if (ne1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            ne1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        ne1Var.n(8);
                                        ne1Var.n(8);
                                        ne1Var.n(8);
                                    }
                                } else {
                                    throw m28.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = ne1Var.f(6) + 1;
                        is5[] is5VarArr = new is5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = ne1Var.e();
                            ne1Var.f(16);
                            ne1Var.f(16);
                            ne1Var.f(8);
                            is5VarArr[i39] = new is5((byte) 4, e2);
                        }
                        if (ne1Var.e()) {
                            odaVar = new oda(ptcVar, xb9Var, bArr, is5VarArr);
                        } else {
                            throw m28.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        odaVar = null;
        this.n = odaVar;
        if (odaVar == null) {
            return true;
        }
        ptc ptcVar2 = (ptc) odaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ptcVar2.g);
        arrayList.add((byte[]) odaVar.c);
        fj7 a = qtc.a(or5.r((String[]) ((xb9) odaVar.b).b));
        iq4 iq4Var = new iq4();
        iq4Var.r = oj7.n("audio/ogg");
        iq4Var.s = oj7.n("audio/vorbis");
        iq4Var.i = ptcVar2.d;
        iq4Var.j = ptcVar2.c;
        iq4Var.M = ptcVar2.a;
        iq4Var.O = ptcVar2.b;
        iq4Var.v = arrayList;
        iq4Var.l = a;
        thbVar.b = new jq4(iq4Var);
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
