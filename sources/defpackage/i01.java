package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = wkc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(z58 z58Var) {
        int i = z58Var.b;
        z58Var.O(4);
        if (z58Var.m() != 1751411826) {
            i += 4;
        }
        z58Var.N(i);
    }

    public static void b(defpackage.z58 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.st3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(z58, int, int, int, int, java.lang.String, boolean, st3, e01, int):void");
    }

    public static c01 c(int i, z58 z58Var) {
        long j;
        z58Var.N(i + 12);
        z58Var.O(1);
        d(z58Var);
        z58Var.O(2);
        int A = z58Var.A();
        if ((A & 128) != 0) {
            z58Var.O(2);
        }
        if ((A & 64) != 0) {
            z58Var.O(z58Var.A());
        }
        if ((A & 32) != 0) {
            z58Var.O(2);
        }
        z58Var.O(1);
        d(z58Var);
        String e = gm7.e(z58Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            z58Var.O(4);
            long C = z58Var.C();
            long C2 = z58Var.C();
            z58Var.O(1);
            int d = d(z58Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            z58Var.k(0, d, bArr);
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

    public static int d(z58 z58Var) {
        int A = z58Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = z58Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.xl7 f(defpackage.un7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(un7):xl7");
    }

    public static ao7 g(z58 z58Var) {
        long u;
        long u2;
        z58Var.N(8);
        if (e(z58Var.m()) == 0) {
            u = z58Var.C();
            u2 = z58Var.C();
        } else {
            u = z58Var.u();
            u2 = z58Var.u();
        }
        return new ao7(u, u2, z58Var.C());
    }

    public static Pair h(z58 z58Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        dac dacVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = z58Var.b;
        while (i5 - i < i2) {
            z58Var.N(i5);
            int m = z58Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            due.a("childAtomSize must be positive", z);
            if (z58Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    z58Var.N(i6);
                    int m2 = z58Var.m();
                    int m3 = z58Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(z58Var.m());
                    } else if (m3 == 1935894637) {
                        z58Var.O(4);
                        str = z58Var.y(4, StandardCharsets.UTF_8);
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
                    due.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    due.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            z58Var.N(i9);
                            int m4 = z58Var.m();
                            if (z58Var.m() == 1952804451) {
                                int e = e(z58Var.m());
                                z58Var.O(1);
                                if (e == 0) {
                                    z58Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = z58Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (z58Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = z58Var.A();
                                byte[] bArr2 = new byte[16];
                                z58Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = z58Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    z58Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                dacVar = new dac(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            dacVar = null;
                            break;
                        }
                    }
                    if (dacVar != null) {
                        z5 = true;
                    }
                    due.a("tenc atom is mandatory", z5);
                    String str2 = wkc.a;
                    create = Pair.create(num, dacVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.z58 r62, defpackage.g01 r63, java.lang.String r64, defpackage.st3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(z58, g01, java.lang.String, st3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.un7 r58, defpackage.fy4 r59, long r60, defpackage.st3 r62, boolean r63, boolean r64, defpackage.pv4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(un7, fy4, long, st3, boolean, boolean, pv4, boolean):java.util.ArrayList");
    }

    public static defpackage.xl7 k(defpackage.vn7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(vn7, boolean):xl7");
    }
}
