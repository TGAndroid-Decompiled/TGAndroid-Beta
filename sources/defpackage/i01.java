package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = pmc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(t68 t68Var) {
        int i = t68Var.b;
        t68Var.O(4);
        if (t68Var.m() != 1751411826) {
            i += 4;
        }
        t68Var.N(i);
    }

    public static void b(defpackage.t68 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.hu3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(t68, int, int, int, int, java.lang.String, boolean, hu3, e01, int):void");
    }

    public static c01 c(int i, t68 t68Var) {
        long j;
        t68Var.N(i + 12);
        t68Var.O(1);
        d(t68Var);
        t68Var.O(2);
        int A = t68Var.A();
        if ((A & 128) != 0) {
            t68Var.O(2);
        }
        if ((A & 64) != 0) {
            t68Var.O(t68Var.A());
        }
        if ((A & 32) != 0) {
            t68Var.O(2);
        }
        t68Var.O(1);
        d(t68Var);
        String e = um7.e(t68Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            t68Var.O(4);
            long C = t68Var.C();
            long C2 = t68Var.C();
            t68Var.O(1);
            int d = d(t68Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            t68Var.k(0, d, bArr);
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

    public static int d(t68 t68Var) {
        int A = t68Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = t68Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.lm7 f(defpackage.io7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(io7):lm7");
    }

    public static oo7 g(t68 t68Var) {
        long u;
        long u2;
        t68Var.N(8);
        if (e(t68Var.m()) == 0) {
            u = t68Var.C();
            u2 = t68Var.C();
        } else {
            u = t68Var.u();
            u2 = t68Var.u();
        }
        return new oo7(u, u2, t68Var.C());
    }

    public static Pair h(t68 t68Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        zbc zbcVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = t68Var.b;
        while (i5 - i < i2) {
            t68Var.N(i5);
            int m = t68Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            fwe.a("childAtomSize must be positive", z);
            if (t68Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    t68Var.N(i6);
                    int m2 = t68Var.m();
                    int m3 = t68Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(t68Var.m());
                    } else if (m3 == 1935894637) {
                        t68Var.O(4);
                        str = t68Var.y(4, StandardCharsets.UTF_8);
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
                    fwe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    fwe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            t68Var.N(i9);
                            int m4 = t68Var.m();
                            if (t68Var.m() == 1952804451) {
                                int e = e(t68Var.m());
                                t68Var.O(1);
                                if (e == 0) {
                                    t68Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = t68Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (t68Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = t68Var.A();
                                byte[] bArr2 = new byte[16];
                                t68Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = t68Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    t68Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                zbcVar = new zbc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            zbcVar = null;
                            break;
                        }
                    }
                    if (zbcVar != null) {
                        z5 = true;
                    }
                    fwe.a("tenc atom is mandatory", z5);
                    String str2 = pmc.a;
                    create = Pair.create(num, zbcVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.t68 r66, defpackage.g01 r67, java.lang.String r68, defpackage.hu3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(t68, g01, java.lang.String, hu3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.io7 r58, defpackage.uy4 r59, long r60, defpackage.hu3 r62, boolean r63, boolean r64, defpackage.dw4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(io7, uy4, long, hu3, boolean, boolean, dw4, boolean):java.util.ArrayList");
    }

    public static defpackage.lm7 k(defpackage.jo7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(jo7, boolean):lm7");
    }
}
