package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class kwc extends mkb {
    public zfa n;
    public int o;
    public boolean p;
    public lwc q;
    public n59 r;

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
        lwc lwcVar = this.q;
        if (lwcVar != null) {
            i = lwcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(r48 r48Var) {
        int i;
        int i2 = 0;
        if ((r48Var.a[0] & 1) == 1) {
            return -1L;
        }
        zfa zfaVar = this.n;
        zfaVar.getClass();
        byte b = r48Var.a[0];
        lwc lwcVar = (lwc) zfaVar.a;
        st5[] st5VarArr = (st5[]) zfaVar.d;
        if (st5VarArr[(b >> 1) & (255 >>> (8 - nbf.a(st5VarArr.length - 1)))].b) {
            i = lwcVar.f;
        } else {
            i = lwcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = r48Var.a;
        int length = bArr.length;
        int i4 = r48Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            r48Var.L(copyOf.length, copyOf);
        } else {
            r48Var.M(i4);
        }
        byte[] bArr2 = r48Var.a;
        int i5 = r48Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(r48 r48Var, long j, xp4 xp4Var) {
        zfa zfaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((or4) xp4Var.b).getClass();
            return false;
        }
        lwc lwcVar = this.q;
        int i5 = 4;
        if (lwcVar == null) {
            nbf.c(1, r48Var, false);
            r48Var.s();
            int A = r48Var.A();
            int s = r48Var.s();
            int o = r48Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = r48Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            r48Var.o();
            int A2 = r48Var.A();
            r48Var.A();
            this.q = new lwc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(r48Var.a, r48Var.c));
        } else {
            n59 n59Var = this.r;
            if (n59Var == null) {
                this.r = nbf.b(r48Var, true, true);
            } else {
                int i6 = r48Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(r48Var.a, 0, bArr, 0, i6);
                short s2 = lwcVar.a;
                int i7 = 5;
                nbf.c(5, r48Var, false);
                int A3 = r48Var.A() + 1;
                ef1 ef1Var = new ef1(r48Var.a);
                int i8 = 3;
                ef1Var.n(r48Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (ef1Var.f(24) == 5653314) {
                            int f = ef1Var.f(16);
                            int f2 = ef1Var.f(24);
                            if (!ef1Var.e()) {
                                boolean e = ef1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (ef1Var.e()) {
                                            ef1Var.n(5);
                                        }
                                    } else {
                                        ef1Var.n(5);
                                    }
                                }
                            } else {
                                ef1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += ef1Var.f(nbf.a(f2 - i14))) {
                                }
                            }
                            int f3 = ef1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    ef1Var.n(32);
                                    ef1Var.n(32);
                                    int f4 = ef1Var.f(4) + 1;
                                    ef1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    ef1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw u48.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw u48.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((ef1Var.d << 3) + ef1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = ef1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (ef1Var.f(16) != 0) {
                                throw u48.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = ef1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = ef1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = ef1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = ef1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = ef1Var.f(i12) + 1;
                                        int f10 = ef1Var.f(i10);
                                        if (f10 > 0) {
                                            ef1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            ef1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    ef1Var.n(i10);
                                    int f11 = ef1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            ef1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw u48.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                ef1Var.n(8);
                                ef1Var.n(16);
                                ef1Var.n(16);
                                ef1Var.n(6);
                                ef1Var.n(8);
                                int f12 = ef1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    ef1Var.n(i28);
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
                        int f13 = ef1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (ef1Var.f(16) <= 2) {
                                ef1Var.n(24);
                                ef1Var.n(24);
                                ef1Var.n(24);
                                int f14 = ef1Var.f(i15) + 1;
                                ef1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = ef1Var.f(3);
                                    if (ef1Var.e()) {
                                        i2 = ef1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            ef1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw u48.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = ef1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = ef1Var.f(16);
                            if (f17 != 0) {
                                vnd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (ef1Var.e()) {
                                    i = ef1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (ef1Var.e()) {
                                    int f18 = ef1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        ef1Var.n(nbf.a(i36));
                                        ef1Var.n(nbf.a(i36));
                                    }
                                }
                                if (ef1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            ef1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        ef1Var.n(8);
                                        ef1Var.n(8);
                                        ef1Var.n(8);
                                    }
                                } else {
                                    throw u48.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = ef1Var.f(6) + 1;
                        st5[] st5VarArr = new st5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = ef1Var.e();
                            ef1Var.f(16);
                            ef1Var.f(16);
                            ef1Var.f(8);
                            st5VarArr[i39] = new st5((byte) 4, e2);
                        }
                        if (ef1Var.e()) {
                            zfaVar = new zfa(lwcVar, n59Var, bArr, st5VarArr);
                        } else {
                            throw u48.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        zfaVar = null;
        this.n = zfaVar;
        if (zfaVar == null) {
            return true;
        }
        lwc lwcVar2 = (lwc) zfaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(lwcVar2.g);
        arrayList.add((byte[]) zfaVar.c);
        rk7 a = mwc.a(ys5.r((String[]) ((n59) zfaVar.b).b));
        nr4 nr4Var = new nr4();
        nr4Var.r = al7.n("audio/ogg");
        nr4Var.s = al7.n("audio/vorbis");
        nr4Var.i = lwcVar2.d;
        nr4Var.j = lwcVar2.c;
        nr4Var.M = lwcVar2.a;
        nr4Var.O = lwcVar2.b;
        nr4Var.v = arrayList;
        nr4Var.l = a;
        xp4Var.b = new or4(nr4Var);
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
