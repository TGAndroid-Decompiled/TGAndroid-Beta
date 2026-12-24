package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class i2d extends apb {
    public xcd n;
    public int o;
    public boolean p;
    public j2d q;
    public k59 r;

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
        j2d j2dVar = this.q;
        if (j2dVar != null) {
            i = j2dVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(m88 m88Var) {
        int i;
        int i2 = 0;
        if ((m88Var.a[0] & 1) == 1) {
            return -1L;
        }
        xcd xcdVar = this.n;
        xcdVar.getClass();
        byte b = m88Var.a[0];
        j2d j2dVar = (j2d) xcdVar.a;
        fw5[] fw5VarArr = (fw5[]) xcdVar.d;
        if (fw5VarArr[(b >> 1) & (255 >>> (8 - nhf.a(fw5VarArr.length - 1)))].b) {
            i = j2dVar.f;
        } else {
            i = j2dVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = m88Var.a;
        int length = bArr.length;
        int i4 = m88Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            m88Var.L(copyOf.length, copyOf);
        } else {
            m88Var.M(i4);
        }
        byte[] bArr2 = m88Var.a;
        int i5 = m88Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(m88 m88Var, long j, zob zobVar) {
        xcd xcdVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((is4) zobVar.b).getClass();
            return false;
        }
        j2d j2dVar = this.q;
        int i5 = 4;
        if (j2dVar == null) {
            nhf.c(1, m88Var, false);
            m88Var.s();
            int A = m88Var.A();
            int s = m88Var.s();
            int o = m88Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = m88Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            m88Var.o();
            int A2 = m88Var.A();
            m88Var.A();
            this.q = new j2d(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(m88Var.a, m88Var.c));
        } else {
            k59 k59Var = this.r;
            if (k59Var == null) {
                this.r = nhf.b(m88Var, true, true);
            } else {
                int i6 = m88Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(m88Var.a, 0, bArr, 0, i6);
                short s2 = j2dVar.a;
                int i7 = 5;
                nhf.c(5, m88Var, false);
                int A3 = m88Var.A() + 1;
                jf1 jf1Var = new jf1(m88Var.a);
                int i8 = 3;
                jf1Var.n(m88Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (jf1Var.f(24) == 5653314) {
                            int f = jf1Var.f(16);
                            int f2 = jf1Var.f(24);
                            if (!jf1Var.e()) {
                                boolean e = jf1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (jf1Var.e()) {
                                            jf1Var.n(5);
                                        }
                                    } else {
                                        jf1Var.n(5);
                                    }
                                }
                            } else {
                                jf1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += jf1Var.f(nhf.a(f2 - i14))) {
                                }
                            }
                            int f3 = jf1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    jf1Var.n(32);
                                    jf1Var.n(32);
                                    int f4 = jf1Var.f(4) + 1;
                                    jf1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    jf1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw p88.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw p88.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((jf1Var.d << 3) + jf1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = jf1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (jf1Var.f(16) != 0) {
                                throw p88.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = jf1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = jf1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = jf1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = jf1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = jf1Var.f(i12) + 1;
                                        int f10 = jf1Var.f(i10);
                                        if (f10 > 0) {
                                            jf1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            jf1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    jf1Var.n(i10);
                                    int f11 = jf1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            jf1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw p88.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                jf1Var.n(8);
                                jf1Var.n(16);
                                jf1Var.n(16);
                                jf1Var.n(6);
                                jf1Var.n(8);
                                int f12 = jf1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    jf1Var.n(i28);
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
                        int f13 = jf1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (jf1Var.f(16) <= 2) {
                                jf1Var.n(24);
                                jf1Var.n(24);
                                jf1Var.n(24);
                                int f14 = jf1Var.f(i15) + 1;
                                jf1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = jf1Var.f(3);
                                    if (jf1Var.e()) {
                                        i2 = jf1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            jf1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw p88.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = jf1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = jf1Var.f(16);
                            if (f17 != 0) {
                                rtd.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (jf1Var.e()) {
                                    i = jf1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (jf1Var.e()) {
                                    int f18 = jf1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        jf1Var.n(nhf.a(i36));
                                        jf1Var.n(nhf.a(i36));
                                    }
                                }
                                if (jf1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            jf1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        jf1Var.n(8);
                                        jf1Var.n(8);
                                        jf1Var.n(8);
                                    }
                                } else {
                                    throw p88.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = jf1Var.f(6) + 1;
                        fw5[] fw5VarArr = new fw5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = jf1Var.e();
                            jf1Var.f(16);
                            jf1Var.f(16);
                            jf1Var.f(8);
                            fw5VarArr[i39] = new fw5((byte) 4, e2);
                        }
                        if (jf1Var.e()) {
                            xcdVar = new xcd(j2dVar, k59Var, bArr, fw5VarArr);
                        } else {
                            throw p88.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        xcdVar = null;
        this.n = xcdVar;
        if (xcdVar == null) {
            return true;
        }
        j2d j2dVar2 = (j2d) xcdVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(j2dVar2.g);
        arrayList.add((byte[]) xcdVar.c);
        pn7 a = k2d.a(lv5.r((String[]) ((k59) xcdVar.b).b));
        hs4 hs4Var = new hs4();
        hs4Var.r = yn7.n("audio/ogg");
        hs4Var.s = yn7.n("audio/vorbis");
        hs4Var.i = j2dVar2.d;
        hs4Var.j = j2dVar2.c;
        hs4Var.M = j2dVar2.a;
        hs4Var.O = j2dVar2.b;
        hs4Var.v = arrayList;
        hs4Var.l = a;
        zobVar.b = new is4(hs4Var);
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
