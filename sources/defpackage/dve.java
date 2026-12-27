package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class dve extends nwb {
    public ira n;
    public int o;
    public boolean p;
    public eve q;
    public g9a r;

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
        eve eveVar = this.q;
        if (eveVar != null) {
            i = eveVar.e;
        }
        this.o = i;
    }

    @Override
    public final long b(te8 te8Var) {
        int i;
        int i2 = 0;
        if ((te8Var.a[0] & 1) == 1) {
            return -1L;
        }
        ira iraVar = this.n;
        iraVar.getClass();
        byte b = te8Var.a[0];
        eve eveVar = (eve) iraVar.b;
        p16[] p16VarArr = (p16[]) iraVar.e;
        if (p16VarArr[(b >> 1) & (255 >>> (8 - dbh.a(p16VarArr.length - 1)))].b) {
            i = eveVar.f;
        } else {
            i = eveVar.e;
        }
        int i3 = this.o;
        if (this.p) {
            i2 = (i3 + i) / 4;
        }
        long j = i2;
        byte[] bArr = te8Var.a;
        int length = bArr.length;
        int i4 = te8Var.c + 4;
        if (length < i4) {
            byte[] copyOf = Arrays.copyOf(bArr, i4);
            te8Var.L(copyOf.length, copyOf);
        } else {
            te8Var.M(i4);
        }
        byte[] bArr2 = te8Var.a;
        int i5 = te8Var.c;
        bArr2[i5 - 4] = (byte) (j & 255);
        bArr2[i5 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i5 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i5 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override
    public final boolean c(te8 te8Var, long j, l8b l8bVar) {
        ira iraVar;
        int i;
        int i2;
        long j2;
        int i3;
        int i4;
        if (this.n != null) {
            ((cx4) l8bVar.b).getClass();
            return false;
        }
        eve eveVar = this.q;
        int i5 = 4;
        if (eveVar == null) {
            dbh.c(1, te8Var, false);
            te8Var.s();
            int A = te8Var.A();
            int s = te8Var.s();
            int o = te8Var.o();
            if (o <= 0) {
                i3 = -1;
            } else {
                i3 = o;
            }
            int o2 = te8Var.o();
            if (o2 <= 0) {
                i4 = -1;
            } else {
                i4 = o2;
            }
            te8Var.o();
            int A2 = te8Var.A();
            te8Var.A();
            this.q = new eve(A, s, i3, i4, (int) Math.pow(2.0d, A2 & 15), (int) Math.pow(2.0d, (A2 & 240) >> 4), Arrays.copyOf(te8Var.a, te8Var.c));
        } else {
            g9a g9aVar = this.r;
            if (g9aVar == null) {
                this.r = dbh.b(te8Var, true, true);
            } else {
                int i6 = te8Var.c;
                byte[] bArr = new byte[i6];
                System.arraycopy(te8Var.a, 0, bArr, 0, i6);
                short s2 = eveVar.a;
                int i7 = 5;
                dbh.c(5, te8Var, false);
                int A3 = te8Var.A() + 1;
                xg1 xg1Var = new xg1(te8Var.a);
                int i8 = 3;
                xg1Var.n(te8Var.b << 3);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = i8;
                    int i12 = 16;
                    if (i9 < A3) {
                        if (xg1Var.f(24) == 5653314) {
                            int f = xg1Var.f(16);
                            int f2 = xg1Var.f(24);
                            if (!xg1Var.e()) {
                                boolean e = xg1Var.e();
                                for (int i13 = 0; i13 < f2; i13++) {
                                    if (e) {
                                        if (xg1Var.e()) {
                                            xg1Var.n(i7);
                                        }
                                    } else {
                                        xg1Var.n(i7);
                                    }
                                }
                            } else {
                                xg1Var.n(i7);
                                for (int i14 = 0; i14 < f2; i14 += xg1Var.f(dbh.a(f2 - i14))) {
                                }
                            }
                            int f3 = xg1Var.f(i5);
                            if (f3 <= 2) {
                                if (f3 == 1 || f3 == 2) {
                                    xg1Var.n(32);
                                    xg1Var.n(32);
                                    int f4 = xg1Var.f(i5) + 1;
                                    xg1Var.n(1);
                                    if (f3 == 1) {
                                        if (f != 0) {
                                            j2 = (long) Math.floor(Math.pow(f2, 1.0d / f));
                                        } else {
                                            j2 = 0;
                                        }
                                    } else {
                                        j2 = f2 * f;
                                    }
                                    xg1Var.n((int) (j2 * f4));
                                }
                                i9++;
                                i8 = i11;
                                i5 = 4;
                                i7 = 5;
                            } else {
                                throw we8.a("lookup type greater than 2 not decodable: " + f3, null);
                            }
                        } else {
                            throw we8.a("expected code book to start with [0x56, 0x43, 0x42] at " + ((xg1Var.d << 3) + xg1Var.e), null);
                        }
                    } else {
                        int i15 = 6;
                        int f5 = xg1Var.f(6) + 1;
                        for (int i16 = 0; i16 < f5; i16++) {
                            if (xg1Var.f(16) != 0) {
                                throw we8.a("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i17 = 1;
                        int f6 = xg1Var.f(6) + 1;
                        int i18 = 0;
                        while (i18 < f6) {
                            int f7 = xg1Var.f(i12);
                            if (f7 != 0) {
                                if (f7 == i17) {
                                    int f8 = xg1Var.f(5);
                                    int[] iArr = new int[f8];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < f8; i20++) {
                                        int f9 = xg1Var.f(4);
                                        iArr[i20] = f9;
                                        if (f9 > i19) {
                                            i19 = f9;
                                        }
                                    }
                                    int i21 = i19 + 1;
                                    int[] iArr2 = new int[i21];
                                    int i22 = 0;
                                    while (i22 < i21) {
                                        iArr2[i22] = xg1Var.f(i11) + 1;
                                        int f10 = xg1Var.f(i10);
                                        if (f10 > 0) {
                                            xg1Var.n(8);
                                        }
                                        int i23 = i21;
                                        int i24 = 0;
                                        for (int i25 = 1; i24 < (i25 << f10); i25 = 1) {
                                            xg1Var.n(8);
                                            i24++;
                                        }
                                        i22++;
                                        i21 = i23;
                                        i11 = 3;
                                        i10 = 2;
                                    }
                                    xg1Var.n(i10);
                                    int f11 = xg1Var.f(4);
                                    int i26 = 0;
                                    int i27 = 0;
                                    for (int i28 = 0; i28 < f8; i28++) {
                                        i26 += iArr2[iArr[i28]];
                                        while (i27 < i26) {
                                            xg1Var.n(f11);
                                            i27++;
                                        }
                                    }
                                } else {
                                    throw we8.a("floor type greater than 1 not decodable: " + f7, null);
                                }
                            } else {
                                int i29 = 8;
                                xg1Var.n(8);
                                xg1Var.n(16);
                                xg1Var.n(16);
                                xg1Var.n(6);
                                xg1Var.n(8);
                                int f12 = xg1Var.f(4) + 1;
                                int i30 = 0;
                                while (i30 < f12) {
                                    xg1Var.n(i29);
                                    i30++;
                                    i29 = 8;
                                }
                            }
                            i18++;
                            i11 = 3;
                            i15 = 6;
                            i10 = 2;
                            i17 = 1;
                            i12 = 16;
                        }
                        int i31 = i15;
                        int f13 = xg1Var.f(i31) + 1;
                        int i32 = 0;
                        while (i32 < f13) {
                            if (xg1Var.f(16) <= 2) {
                                xg1Var.n(24);
                                xg1Var.n(24);
                                xg1Var.n(24);
                                int f14 = xg1Var.f(i31) + 1;
                                xg1Var.n(8);
                                int[] iArr3 = new int[f14];
                                for (int i33 = 0; i33 < f14; i33++) {
                                    int f15 = xg1Var.f(3);
                                    if (xg1Var.e()) {
                                        i2 = xg1Var.f(5);
                                    } else {
                                        i2 = 0;
                                    }
                                    iArr3[i33] = (i2 << 3) + f15;
                                }
                                for (int i34 = 0; i34 < f14; i34++) {
                                    for (int i35 = 0; i35 < 8; i35++) {
                                        if ((iArr3[i34] & (1 << i35)) != 0) {
                                            xg1Var.n(8);
                                        }
                                    }
                                }
                                i32++;
                                i31 = 6;
                            } else {
                                throw we8.a("residueType greater than 2 is not decodable", null);
                            }
                        }
                        int f16 = xg1Var.f(i31) + 1;
                        for (int i36 = 0; i36 < f16; i36++) {
                            int f17 = xg1Var.f(16);
                            if (f17 != 0) {
                                rmf.d("VorbisUtil", "mapping type other than 0 not supported: " + f17);
                            } else {
                                if (xg1Var.e()) {
                                    i = xg1Var.f(4) + 1;
                                } else {
                                    i = 1;
                                }
                                if (xg1Var.e()) {
                                    int f18 = xg1Var.f(8) + 1;
                                    for (int i37 = 0; i37 < f18; i37++) {
                                        int i38 = s2 - 1;
                                        xg1Var.n(dbh.a(i38));
                                        xg1Var.n(dbh.a(i38));
                                    }
                                }
                                if (xg1Var.f(2) == 0) {
                                    if (i > 1) {
                                        for (int i39 = 0; i39 < s2; i39++) {
                                            xg1Var.n(4);
                                        }
                                    }
                                    for (int i40 = 0; i40 < i; i40++) {
                                        xg1Var.n(8);
                                        xg1Var.n(8);
                                        xg1Var.n(8);
                                    }
                                } else {
                                    throw we8.a("to reserved bits must be zero after mapping coupling steps", null);
                                }
                            }
                        }
                        int f19 = xg1Var.f(6) + 1;
                        p16[] p16VarArr = new p16[f19];
                        for (int i41 = 0; i41 < f19; i41++) {
                            boolean e2 = xg1Var.e();
                            xg1Var.f(16);
                            xg1Var.f(16);
                            xg1Var.f(8);
                            p16VarArr[i41] = new p16((byte) 4, e2);
                        }
                        if (xg1Var.e()) {
                            iraVar = new ira(eveVar, g9aVar, bArr, p16VarArr, false, (byte) 20);
                        } else {
                            throw we8.a("framing bit after modes not set as expected", null);
                        }
                    }
                }
            }
        }
        iraVar = null;
        this.n = iraVar;
        if (iraVar == null) {
            return true;
        }
        eve eveVar2 = (eve) iraVar.b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(eveVar2.g);
        arrayList.add((byte[]) iraVar.d);
        mt7 a = fve.a(t06.r((String[]) ((g9a) iraVar.c).b));
        bx4 bx4Var = new bx4();
        bx4Var.r = vt7.n("audio/ogg");
        bx4Var.s = vt7.n("audio/vorbis");
        bx4Var.i = eveVar2.d;
        bx4Var.j = eveVar2.c;
        bx4Var.M = eveVar2.a;
        bx4Var.O = eveVar2.b;
        bx4Var.v = arrayList;
        bx4Var.l = a;
        l8bVar.b = new cx4(bx4Var);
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
