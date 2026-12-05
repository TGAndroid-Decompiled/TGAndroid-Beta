package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class dwc extends ekb {
    public ofa n;
    public int o;
    public boolean p;
    public ewc q;
    public e59 r;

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
        ewc ewcVar = this.q;
        if (ewcVar != null) {
            i = ewcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(l48 l48Var) {
        int i;
        int i2 = 0;
        if ((l48Var.a[0] & 1) == 1) {
            return -1L;
        }
        ofa ofaVar = this.n;
        ofaVar.getClass();
        byte b = l48Var.a[0];
        ewc ewcVar = (ewc) ofaVar.a;
        lt5[] lt5VarArr = (lt5[]) ofaVar.d;
        if (lt5VarArr[(b >> 1) & (255 >>> (8 - hbf.a(lt5VarArr.length - 1)))].b) {
            i = ewcVar.f;
        } else {
            i = ewcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = l48Var.a;
        int length = bArr.length;
        int i4 = l48Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            l48Var.L(copyOf.length, copyOf);
        } else {
            l48Var.M(i4);
        }
        byte[] bArr2 = l48Var.a;
        int i5 = l48Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(l48 l48Var, long j, dkb dkbVar) {
        ofa ofaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((mr4) dkbVar.b).getClass();
            return false;
        }
        ewc ewcVar = this.q;
        int i5 = 4;
        if (ewcVar == null) {
            hbf.c(1, l48Var, false);
            l48Var.s();
            int A = l48Var.A();
            int s = l48Var.s();
            int o = l48Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = l48Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            l48Var.o();
            int A2 = l48Var.A();
            l48Var.A();
            this.q = new ewc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(l48Var.a, l48Var.c));
        } else {
            e59 e59Var = this.r;
            if (e59Var == null) {
                this.r = hbf.b(l48Var, true, true);
            } else {
                int i6 = l48Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(l48Var.a, 0, bArr, 0, i6);
                short s2 = ewcVar.a;
                int i7 = 5;
                hbf.c(5, l48Var, false);
                int A3 = l48Var.A() + 1;
                af1 af1Var = new af1(l48Var.a);
                int i8 = 3;
                af1Var.n(l48Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (af1Var.f(24) == 5653314) {
                            int f = af1Var.f(16);
                            int f2 = af1Var.f(24);
                            if (!af1Var.e()) {
                                boolean e = af1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (af1Var.e()) {
                                            af1Var.n(5);
                                        }
                                    } else {
                                        af1Var.n(5);
                                    }
                                }
                            } else {
                                af1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += af1Var.f(hbf.a(f2 - i14))) {
                                }
                            }
                            int f3 = af1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    af1Var.n(32);
                                    af1Var.n(32);
                                    int f4 = af1Var.f(4) + 1;
                                    af1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    af1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw o48.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw o48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((af1Var.d << 3) + af1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = af1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (af1Var.f(16) != 0) {
                                throw o48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = af1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = af1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = af1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = af1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = af1Var.f(i12) + 1;
                                        int f10 = af1Var.f(i10);
                                        if (f10 > 0) {
                                            af1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            af1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    af1Var.n(i10);
                                    int f11 = af1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            af1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw o48.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                af1Var.n(8);
                                af1Var.n(16);
                                af1Var.n(16);
                                af1Var.n(6);
                                af1Var.n(8);
                                int f12 = af1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    af1Var.n(i28);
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
                        int f13 = af1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (af1Var.f(16) <= 2) {
                                af1Var.n(24);
                                af1Var.n(24);
                                af1Var.n(24);
                                int f14 = af1Var.f(i15) + 1;
                                af1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = af1Var.f(3);
                                    if (af1Var.e()) {
                                        i2 = af1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            af1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw o48.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = af1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = af1Var.f(16);
                            if (f17 != 0) {
                                qnd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (af1Var.e()) {
                                    i = af1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (af1Var.e()) {
                                    int f18 = af1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        af1Var.n(hbf.a(i36));
                                        af1Var.n(hbf.a(i36));
                                    }
                                }
                                if (af1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            af1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        af1Var.n(8);
                                        af1Var.n(8);
                                        af1Var.n(8);
                                    }
                                } else {
                                    throw o48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = af1Var.f(6) + 1;
                        lt5[] lt5VarArr = new lt5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = af1Var.e();
                            af1Var.f(16);
                            af1Var.f(16);
                            af1Var.f(8);
                            lt5VarArr[i39] = new lt5((byte) 4, e2);
                        }
                        if (af1Var.e()) {
                            ofaVar = new ofa(ewcVar, e59Var, bArr, lt5VarArr);
                        } else {
                            throw o48.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        ofaVar = null;
        this.n = ofaVar;
        if (ofaVar == null) {
            return true;
        }
        ewc ewcVar2 = (ewc) ofaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ewcVar2.g);
        arrayList.add((byte[]) ofaVar.c);
        lk7 a = fwc.a(rs5.r((String[]) ((e59) ofaVar.b).b));
        lr4 lr4Var = new lr4();
        lr4Var.r = uk7.n("audio/ogg");
        lr4Var.s = uk7.n("audio/vorbis");
        lr4Var.i = ewcVar2.d;
        lr4Var.j = ewcVar2.c;
        lr4Var.M = ewcVar2.a;
        lr4Var.O = ewcVar2.b;
        lr4Var.v = arrayList;
        lr4Var.l = a;
        dkbVar.b = new mr4(lr4Var);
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
