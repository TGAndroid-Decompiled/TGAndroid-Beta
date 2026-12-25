package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class v11 {
    public static final byte[] a;

    static {
        String str = swc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(yd8 yd8Var) {
        int i = yd8Var.b;
        yd8Var.O(4);
        if (yd8Var.m() != 1751411826) {
            i += 4;
        }
        yd8Var.N(i);
    }

    public static void b(defpackage.yd8 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.by3 r55, defpackage.r11 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v11.b(yd8, int, int, int, int, java.lang.String, boolean, by3, r11, int):void");
    }

    public static p11 c(int i, yd8 yd8Var) {
        long j;
        yd8Var.N(i + 12);
        yd8Var.O(1);
        d(yd8Var);
        yd8Var.O(2);
        int A = yd8Var.A();
        if ((A & 128) != 0) {
            yd8Var.O(2);
        }
        if ((A & 64) != 0) {
            yd8Var.O(yd8Var.A());
        }
        if ((A & 32) != 0) {
            yd8Var.O(2);
        }
        yd8Var.O(1);
        d(yd8Var);
        String e = lt7.e(yd8Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            yd8Var.O(4);
            long C = yd8Var.C();
            long C2 = yd8Var.C();
            yd8Var.O(1);
            int d = d(yd8Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            yd8Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new p11(e, bArr, j2, j);
        }
        return new p11(e, null, -1L, -1L);
    }

    public static int d(yd8 yd8Var) {
        int A = yd8Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = yd8Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.ct7 f(defpackage.zu7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v11.f(zu7):ct7");
    }

    public static hv7 g(yd8 yd8Var) {
        long u;
        long u2;
        yd8Var.N(8);
        if (e(yd8Var.m()) == 0) {
            u = yd8Var.C();
            u2 = yd8Var.C();
        } else {
            u = yd8Var.u();
            u2 = yd8Var.u();
        }
        return new hv7(u, u2, yd8Var.C());
    }

    public static Pair h(yd8 yd8Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        flc flcVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = yd8Var.b;
        while (i5 - i < i2) {
            yd8Var.N(i5);
            int m = yd8Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            p8f.a("childAtomSize must be positive", z);
            if (yd8Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    yd8Var.N(i6);
                    int m2 = yd8Var.m();
                    int m3 = yd8Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(yd8Var.m());
                    } else if (m3 == 1935894637) {
                        yd8Var.O(4);
                        str = yd8Var.y(4, StandardCharsets.UTF_8);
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
                    p8f.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    p8f.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            yd8Var.N(i9);
                            int m4 = yd8Var.m();
                            if (yd8Var.m() == 1952804451) {
                                int e = e(yd8Var.m());
                                yd8Var.O(1);
                                if (e == 0) {
                                    yd8Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = yd8Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (yd8Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = yd8Var.A();
                                byte[] bArr2 = new byte[16];
                                yd8Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = yd8Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    yd8Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                flcVar = new flc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            flcVar = null;
                            break;
                        }
                    }
                    if (flcVar != null) {
                        z5 = true;
                    }
                    p8f.a("tenc atom is mandatory", z5);
                    String str2 = swc.a;
                    create = Pair.create(num, flcVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.r11 i(defpackage.yd8 r66, defpackage.t11 r67, java.lang.String r68, defpackage.by3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v11.i(yd8, t11, java.lang.String, by3, boolean):r11");
    }

    public static java.util.ArrayList j(defpackage.zu7 r58, defpackage.z35 r59, long r60, defpackage.by3 r62, boolean r63, boolean r64, defpackage.k15 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v11.j(zu7, z35, long, by3, boolean, boolean, k15, boolean):java.util.ArrayList");
    }

    public static defpackage.ct7 k(defpackage.av7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v11.k(av7, boolean):ct7");
    }
}
