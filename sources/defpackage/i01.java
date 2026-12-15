package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = gmc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(p68 p68Var) {
        int i = p68Var.b;
        p68Var.O(4);
        if (p68Var.m() != 1751411826) {
            i += 4;
        }
        p68Var.N(i);
    }

    public static void b(defpackage.p68 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.eu3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(p68, int, int, int, int, java.lang.String, boolean, eu3, e01, int):void");
    }

    public static c01 c(int i, p68 p68Var) {
        long j;
        p68Var.N(i + 12);
        p68Var.O(1);
        d(p68Var);
        p68Var.O(2);
        int A = p68Var.A();
        if ((A & 128) != 0) {
            p68Var.O(2);
        }
        if ((A & 64) != 0) {
            p68Var.O(p68Var.A());
        }
        if ((A & 32) != 0) {
            p68Var.O(2);
        }
        p68Var.O(1);
        d(p68Var);
        String e = qm7.e(p68Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            p68Var.O(4);
            long C = p68Var.C();
            long C2 = p68Var.C();
            p68Var.O(1);
            int d = d(p68Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            p68Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new c01(e, bArr, j2, j);
        }
        return new c01(e, null, -1L, -1L);
    }

    public static int d(p68 p68Var) {
        int A = p68Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = p68Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.hm7 f(defpackage.eo7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(eo7):hm7");
    }

    public static ko7 g(p68 p68Var) {
        long u;
        long u2;
        p68Var.N(8);
        if (e(p68Var.m()) == 0) {
            u = p68Var.C();
            u2 = p68Var.C();
        } else {
            u = p68Var.u();
            u2 = p68Var.u();
        }
        return new ko7(u, u2, p68Var.C());
    }

    public static Pair h(p68 p68Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        qbc qbcVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = p68Var.b;
        while (i5 - i < i2) {
            p68Var.N(i5);
            int m = p68Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            tve.a("childAtomSize must be positive", z);
            if (p68Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    p68Var.N(i6);
                    int m2 = p68Var.m();
                    int m3 = p68Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(p68Var.m());
                    } else if (m3 == 1935894637) {
                        p68Var.O(4);
                        str = p68Var.y(4, StandardCharsets.UTF_8);
                    } else if (m3 == 1935894633) {
                        i8 = i6;
                        i7 = m2;
                    }
                    i6 += m2;
                }
                byte[] bArr = null;
                if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
                    create = null;
                } else {
                    if (num3 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tve.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tve.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            p68Var.N(i9);
                            int m4 = p68Var.m();
                            if (p68Var.m() == 1952804451) {
                                int e = e(p68Var.m());
                                p68Var.O(1);
                                if (e == 0) {
                                    p68Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = p68Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (p68Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = p68Var.A();
                                byte[] bArr2 = new byte[16];
                                p68Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = p68Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    p68Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                qbcVar = new qbc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            qbcVar = null;
                            break;
                        }
                    }
                    if (qbcVar != null) {
                        z5 = true;
                    }
                    tve.a("tenc atom is mandatory", z5);
                    String str2 = gmc.a;
                    create = Pair.create(num, qbcVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.p68 r66, defpackage.g01 r67, java.lang.String r68, defpackage.eu3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(p68, g01, java.lang.String, eu3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.eo7 r58, defpackage.ry4 r59, long r60, defpackage.eu3 r62, boolean r63, boolean r64, defpackage.aw4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(eo7, ry4, long, eu3, boolean, boolean, aw4, boolean):java.util.ArrayList");
    }

    public static defpackage.hm7 k(defpackage.fo7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(fo7, boolean):hm7");
    }
}
