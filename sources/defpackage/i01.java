package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = nmc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(s68 s68Var) {
        int i = s68Var.b;
        s68Var.O(4);
        if (s68Var.m() != 1751411826) {
            i += 4;
        }
        s68Var.N(i);
    }

    public static void b(defpackage.s68 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.gu3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(s68, int, int, int, int, java.lang.String, boolean, gu3, e01, int):void");
    }

    public static c01 c(int i, s68 s68Var) {
        long j;
        s68Var.N(i + 12);
        s68Var.O(1);
        d(s68Var);
        s68Var.O(2);
        int A = s68Var.A();
        if ((A & 128) != 0) {
            s68Var.O(2);
        }
        if ((A & 64) != 0) {
            s68Var.O(s68Var.A());
        }
        if ((A & 32) != 0) {
            s68Var.O(2);
        }
        s68Var.O(1);
        d(s68Var);
        String e = tm7.e(s68Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            s68Var.O(4);
            long C = s68Var.C();
            long C2 = s68Var.C();
            s68Var.O(1);
            int d = d(s68Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            s68Var.k(0, d, bArr);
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

    public static int d(s68 s68Var) {
        int A = s68Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = s68Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.km7 f(defpackage.ho7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(ho7):km7");
    }

    public static no7 g(s68 s68Var) {
        long u;
        long u2;
        s68Var.N(8);
        if (e(s68Var.m()) == 0) {
            u = s68Var.C();
            u2 = s68Var.C();
        } else {
            u = s68Var.u();
            u2 = s68Var.u();
        }
        return new no7(u, u2, s68Var.C());
    }

    public static Pair h(s68 s68Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        xbc xbcVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = s68Var.b;
        while (i5 - i < i2) {
            s68Var.N(i5);
            int m = s68Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            dwe.a("childAtomSize must be positive", z);
            if (s68Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    s68Var.N(i6);
                    int m2 = s68Var.m();
                    int m3 = s68Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(s68Var.m());
                    } else if (m3 == 1935894637) {
                        s68Var.O(4);
                        str = s68Var.y(4, StandardCharsets.UTF_8);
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
                    dwe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dwe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            s68Var.N(i9);
                            int m4 = s68Var.m();
                            if (s68Var.m() == 1952804451) {
                                int e = e(s68Var.m());
                                s68Var.O(1);
                                if (e == 0) {
                                    s68Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = s68Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (s68Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = s68Var.A();
                                byte[] bArr2 = new byte[16];
                                s68Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = s68Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    s68Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                xbcVar = new xbc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            xbcVar = null;
                            break;
                        }
                    }
                    if (xbcVar != null) {
                        z5 = true;
                    }
                    dwe.a("tenc atom is mandatory", z5);
                    String str2 = nmc.a;
                    create = Pair.create(num, xbcVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.s68 r66, defpackage.g01 r67, java.lang.String r68, defpackage.gu3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(s68, g01, java.lang.String, gu3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.ho7 r58, defpackage.ty4 r59, long r60, defpackage.gu3 r62, boolean r63, boolean r64, defpackage.cw4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(ho7, ty4, long, gu3, boolean, boolean, cw4, boolean):java.util.ArrayList");
    }

    public static defpackage.km7 k(defpackage.io7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(io7, boolean):km7");
    }
}
