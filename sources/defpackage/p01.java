package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class p01 {
    public static final byte[] a;

    static {
        String str = t7f.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(z68 z68Var) {
        int i = z68Var.b;
        z68Var.O(4);
        if (z68Var.m() != 1751411826) {
            i += 4;
        }
        z68Var.N(i);
    }

    public static void b(defpackage.z68 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.wu3 r55, defpackage.l01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.b(z68, int, int, int, int, java.lang.String, boolean, wu3, l01, int):void");
    }

    public static j01 c(int i, z68 z68Var) {
        long j;
        z68Var.N(i + 12);
        z68Var.O(1);
        d(z68Var);
        z68Var.O(2);
        int A = z68Var.A();
        if ((A & 128) != 0) {
            z68Var.O(2);
        }
        if ((A & 64) != 0) {
            z68Var.O(z68Var.A());
        }
        if ((A & 32) != 0) {
            z68Var.O(2);
        }
        z68Var.O(1);
        d(z68Var);
        String e = sm7.e(z68Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            z68Var.O(4);
            long C = z68Var.C();
            long C2 = z68Var.C();
            z68Var.O(1);
            int d = d(z68Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            z68Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new j01(e, bArr, j2, j);
        }
        return new j01(e, null, -1L, -1L);
    }

    public static int d(z68 z68Var) {
        int A = z68Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = z68Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.jm7 f(defpackage.go7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.f(go7):jm7");
    }

    public static oo7 g(z68 z68Var) {
        long u;
        long u2;
        z68Var.N(8);
        if (e(z68Var.m()) == 0) {
            u = z68Var.C();
            u2 = z68Var.C();
        } else {
            u = z68Var.u();
            u2 = z68Var.u();
        }
        return new oo7(u, u2, z68Var.C());
    }

    public static Pair h(z68 z68Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        uwe uweVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = z68Var.b;
        while (i5 - i < i2) {
            z68Var.N(i5);
            int m = z68Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            pkh.a("childAtomSize must be positive", z);
            if (z68Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    z68Var.N(i6);
                    int m2 = z68Var.m();
                    int m3 = z68Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(z68Var.m());
                    } else if (m3 == 1935894637) {
                        z68Var.O(4);
                        str = z68Var.y(4, StandardCharsets.UTF_8);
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
                    pkh.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    pkh.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            z68Var.N(i9);
                            int m4 = z68Var.m();
                            if (z68Var.m() == 1952804451) {
                                int e = e(z68Var.m());
                                z68Var.O(1);
                                if (e == 0) {
                                    z68Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = z68Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (z68Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = z68Var.A();
                                byte[] bArr2 = new byte[16];
                                z68Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = z68Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    z68Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                uweVar = new uwe(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            uweVar = null;
                            break;
                        }
                    }
                    if (uweVar != null) {
                        z5 = true;
                    }
                    pkh.a("tenc atom is mandatory", z5);
                    String str2 = t7f.a;
                    create = Pair.create(num, uweVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.l01 i(defpackage.z68 r62, defpackage.n01 r63, java.lang.String r64, defpackage.wu3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.i(z68, n01, java.lang.String, wu3, boolean):l01");
    }

    public static java.util.ArrayList j(defpackage.go7 r58, defpackage.vz4 r59, long r60, defpackage.wu3 r62, boolean r63, boolean r64, defpackage.gx4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.j(go7, vz4, long, wu3, boolean, boolean, gx4, boolean):java.util.ArrayList");
    }

    public static defpackage.jm7 k(defpackage.ho7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.k(ho7, boolean):jm7");
    }
}
