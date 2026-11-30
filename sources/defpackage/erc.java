package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class erc extends lfb {
    public hba n;
    public int o;
    public boolean p;
    public frc q;
    public r29 r;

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
        frc frcVar = this.q;
        if (frcVar != null) {
            i = frcVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(b08 b08Var) {
        int i;
        int i2 = 0;
        if ((b08Var.a[0] & 1) == 1) {
            return -1L;
        }
        hba hbaVar = this.n;
        hbaVar.getClass();
        byte b = b08Var.a[0];
        frc frcVar = (frc) hbaVar.a;
        iq5[] iq5VarArr = (iq5[]) hbaVar.d;
        if (iq5VarArr[(b >> 1) & (255 >>> (8 - r5f.a(iq5VarArr.length - 1)))].b) {
            i = frcVar.f;
        } else {
            i = frcVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = b08Var.a;
        int length = bArr.length;
        int i4 = b08Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            b08Var.L(copyOf.length, copyOf);
        } else {
            b08Var.M(i4);
        }
        byte[] bArr2 = b08Var.a;
        int i5 = b08Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(b08 b08Var, long j, z9b z9bVar) {
        hba hbaVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((ip4) z9bVar.b).getClass();
            return false;
        }
        frc frcVar = this.q;
        int i5 = 4;
        if (frcVar == null) {
            r5f.c(1, b08Var, false);
            b08Var.s();
            int A = b08Var.A();
            int s = b08Var.s();
            int o = b08Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = b08Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            b08Var.o();
            int A2 = b08Var.A();
            b08Var.A();
            this.q = new frc(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(b08Var.a, b08Var.c));
        } else {
            r29 r29Var = this.r;
            if (r29Var == null) {
                this.r = r5f.b(b08Var, true, true);
            } else {
                int i6 = b08Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(b08Var.a, 0, bArr, 0, i6);
                short s2 = frcVar.a;
                int i7 = 5;
                r5f.c(5, b08Var, false);
                int A3 = b08Var.A() + 1;
                be1 be1Var = new be1(b08Var.a);
                int i8 = 3;
                be1Var.n(b08Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    int i12 = i8;
                    if (i9 < A3) {
                        if (be1Var.f(24) == 5653314) {
                            int f = be1Var.f(16);
                            int f2 = be1Var.f(24);
                            if (!be1Var.e()) {
                                boolean e = be1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (be1Var.e()) {
                                            be1Var.n(5);
                                        }
                                    } else {
                                        be1Var.n(5);
                                    }
                                }
                            } else {
                                be1Var.n(5);
                                for (int i14 = 0; i14 < f2; i14 += be1Var.f(r5f.a(f2 - i14))) {
                                }
                            }
                            int f3 = be1Var.f(4);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    be1Var.n(32);
                                    be1Var.n(32);
                                    int f4 = be1Var.f(4) + 1;
                                    be1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f * f2;
                                    }
                                    be1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i12;
                            } else {
                                throw e08.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw e08.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((be1Var.d << 3) + be1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = be1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (be1Var.f(16) != 0) {
                                throw e08.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = be1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = be1Var.f(i11);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = be1Var.f(i7);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = be1Var.f(i5);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = be1Var.f(i12) + 1;
                                        int f10 = be1Var.f(i10);
                                        if (f10 > 0) {
                                            be1Var.n(8);
                                        }
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << f10); i24 = 1) {
                                            be1Var.n(8);
                                            i23++;
                                        }
                                        i22++;
                                        i12 = 3;
                                        i10 = 2;
                                    }
                                    be1Var.n(i10);
                                    int f11 = be1Var.f(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < f8; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            be1Var.n(f11);
                                            i26++;
                                        }
                                    }
                                } else {
                                    throw e08.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i28 = 8;
                                be1Var.n(8);
                                be1Var.n(16);
                                be1Var.n(16);
                                be1Var.n(6);
                                be1Var.n(8);
                                int f12 = be1Var.f(4) + 1;
                                int i29 = 0;
                                while (i29 < f12) {
                                    be1Var.n(i28);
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
                        int f13 = be1Var.f(i15) + 1;
                        int i30 = 0;
                        while (i30 < f13) {
                            if (be1Var.f(16) <= 2) {
                                be1Var.n(24);
                                be1Var.n(24);
                                be1Var.n(24);
                                int f14 = be1Var.f(i15) + 1;
                                be1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i31 = 0; i31 < f14; i31++) {
                                    int f15 = be1Var.f(3);
                                    if (be1Var.e()) {
                                        i2 = be1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i31] = (i2 << 3) + f15;
                                }
                                for (int i32 = 0; i32 < f14; i32++) {
                                    for (int i33 = 0; i33 < 8; i33++) {
                                        if ((iArr3[i32] & (1 << i33)) != 0) {
                                            be1Var.n(8);
                                        }
                                    }
                                }
                                i30++;
                                i15 = 6;
                            } else {
                                throw e08.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = be1Var.f(i15) + 1;
                        for (int i34 = 0; i34 < f16; i34++) {
                            int f17 = be1Var.f(16);
                            if (f17 != 0) {
                                bid.c("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (be1Var.e()) {
                                    i = be1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (be1Var.e()) {
                                    int f18 = be1Var.f(8) + 1;
                                    for (int i35 = 0; i35 < f18; i35++) {
                                        int i36 = s2 - 1;
                                        be1Var.n(r5f.a(i36));
                                        be1Var.n(r5f.a(i36));
                                    }
                                }
                                if (be1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i37 = 0; i37 < s2; i37++) {
                                            be1Var.n(4);
                                        }
                                    }
                                    for (int i38 = 0; i38 < i; i38++) {
                                        be1Var.n(8);
                                        be1Var.n(8);
                                        be1Var.n(8);
                                    }
                                } else {
                                    throw e08.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = be1Var.f(6) + 1;
                        iq5[] iq5VarArr = new iq5[f19];
                        for (int i39 = 0; i39 < f19; i39++) {
                            boolean e2 = be1Var.e();
                            be1Var.f(16);
                            be1Var.f(16);
                            be1Var.f(8);
                            iq5VarArr[i39] = new iq5((byte) 4, e2);
                        }
                        if (be1Var.e()) {
                            hbaVar = new hba(frcVar, r29Var, bArr, iq5VarArr);
                        } else {
                            throw e08.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        hbaVar = null;
        this.n = hbaVar;
        if (hbaVar == null) {
            return true;
        }
        frc frcVar2 = (frc) hbaVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(frcVar2.g);
        arrayList.add((byte[]) hbaVar.c);
        ch7 a = grc.a(op5.r((String[]) ((r29) hbaVar.b).b));
        hp4 hp4Var = new hp4();
        hp4Var.r = lh7.n("audio/ogg");
        hp4Var.s = lh7.n("audio/vorbis");
        hp4Var.i = frcVar2.d;
        hp4Var.j = frcVar2.c;
        hp4Var.M = frcVar2.a;
        hp4Var.O = frcVar2.b;
        hp4Var.v = arrayList;
        hp4Var.l = a;
        z9bVar.b = new ip4(hp4Var);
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
