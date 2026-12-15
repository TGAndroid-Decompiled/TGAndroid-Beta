package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class bzc extends bnb {
    public s9d n;
    public int o;
    public boolean p;
    public czc q;
    public u89 r;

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
        czc czcVar = this.q;
        if (czcVar != null) {
            i = czcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(v68 v68Var) {
        int i;
        int i2 = 0;
        if ((v68Var.a[0] & 1) == 1) {
            return -1L;
        }
        s9d s9dVar = this.n;
        s9dVar.getClass();
        byte b = v68Var.a[0];
        czc czcVar = (czc) s9dVar.a;
        vv5[] vv5VarArr = (vv5[]) s9dVar.d;
        if (vv5VarArr[(b >> 1) & (255 >>> (8 - hef.a(vv5VarArr.length - 1)))].b) {
            i = czcVar.f;
        } else {
            i = czcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = v68Var.a;
        int length = bArr.length;
        int i4 = v68Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            v68Var.L(copyOf.length, copyOf);
        } else {
            v68Var.M(i4);
        }
        byte[] bArr2 = v68Var.a;
        int i5 = v68Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(v68 v68Var, long j, rq4 rq4Var) {
        s9d s9dVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((is4) rq4Var.b).getClass();
            return false;
        }
        czc czcVar = this.q;
        int i5 = 4;
        if (czcVar == null) {
            hef.c(1, v68Var, false);
            v68Var.s();
            int A = v68Var.A();
            int s = v68Var.s();
            int o = v68Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = v68Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            v68Var.o();
            int A2 = v68Var.A();
            v68Var.A();
            this.q = new czc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(v68Var.a, v68Var.c));
        } else {
            u89 u89Var = this.r;
            if (u89Var == null) {
                this.r = hef.b(v68Var, true, true);
            } else {
                int i6 = v68Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(v68Var.a, 0, bArr, 0, i6);
                short s2 = czcVar.a;
                int i7 = 5;
                hef.c(5, v68Var, false);
                int A3 = v68Var.A() + 1;
                nf1 nf1Var = new nf1(v68Var.a);
                int i8 = 3;
                nf1Var.n(v68Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (nf1Var.f(24) == 5653314) {
                            int f = nf1Var.f(16);
                            int f2 = nf1Var.f(24);
                            if (!nf1Var.e()) {
                                boolean e = nf1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (nf1Var.e()) {
                                            nf1Var.n(5);
                                        }
                                    } else {
                                        nf1Var.n(5);
                                    }
                                }
                            } else {
                                nf1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += nf1Var.f(hef.a(f2 - i14))) {
                                }
                            }
                            int f3 = nf1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    nf1Var.n(32);
                                    nf1Var.n(32);
                                    int f4 = nf1Var.f(4) + 1;
                                    nf1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    nf1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw y68.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw y68.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((nf1Var.d << 3) + nf1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = nf1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (nf1Var.f(16) != 0) {
                                throw y68.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = nf1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = nf1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = nf1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = nf1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = nf1Var.f(i12) + 1;
                                        int f10 = nf1Var.f(i10);
                                        if (f10 > 0) {
                                            nf1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            nf1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    nf1Var.n(i10);
                                    int f11 = nf1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            nf1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw y68.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                nf1Var.n(8);
                                nf1Var.n(16);
                                nf1Var.n(16);
                                nf1Var.n(6);
                                nf1Var.n(8);
                                int f12 = nf1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    nf1Var.n(i28);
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
                        int f13 = nf1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (nf1Var.f(16) <= 2) {
                                nf1Var.n(24);
                                nf1Var.n(24);
                                nf1Var.n(24);
                                int f14 = nf1Var.f(i15) + 1;
                                nf1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = nf1Var.f(3);
                                    if (nf1Var.e()) {
                                        i2 = nf1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            nf1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw y68.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = nf1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = nf1Var.f(16);
                            if (f17 != 0) {
                                nqd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (nf1Var.e()) {
                                    i = nf1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (nf1Var.e()) {
                                    int f18 = nf1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        nf1Var.n(hef.a(i36));
                                        nf1Var.n(hef.a(i36));
                                    }
                                }
                                if (nf1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            nf1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        nf1Var.n(8);
                                        nf1Var.n(8);
                                        nf1Var.n(8);
                                    }
                                } else {
                                    throw y68.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = nf1Var.f(6) + 1;
                        vv5[] vv5VarArr = new vv5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = nf1Var.e();
                            nf1Var.f(16);
                            nf1Var.f(16);
                            nf1Var.f(8);
                            vv5VarArr[i39] = new vv5((byte) 4, e2);
                        }
                        if (nf1Var.e()) {
                            s9dVar = new s9d(czcVar, u89Var, bArr, vv5VarArr);
                        } else {
                            throw y68.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        s9dVar = null;
        this.n = s9dVar;
        if (s9dVar == null) {
            return true;
        }
        czc czcVar2 = (czc) s9dVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(czcVar2.g);
        arrayList.add((byte[]) s9dVar.c);
        nm7 a = dzc.a(bv5.r((String[]) ((u89) s9dVar.b).b));
        hs4 hs4Var = new hs4();
        hs4Var.r = wm7.n("audio/ogg");
        hs4Var.s = wm7.n("audio/vorbis");
        hs4Var.i = czcVar2.d;
        hs4Var.j = czcVar2.c;
        hs4Var.M = czcVar2.a;
        hs4Var.O = czcVar2.b;
        hs4Var.v = arrayList;
        hs4Var.l = a;
        rq4Var.b = new is4(hs4Var);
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
