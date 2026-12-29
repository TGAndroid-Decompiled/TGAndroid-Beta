package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class q01 {
    public static final byte[] a;

    static {
        String str = lbf.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(r88 r88Var) {
        int i = r88Var.b;
        r88Var.O(4);
        if (r88Var.m() != 1751411826) {
            i += 4;
        }
        r88Var.N(i);
    }

    public static void b(defpackage.r88 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.xu3 r55, defpackage.l01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.b(r88, int, int, int, int, java.lang.String, boolean, xu3, l01, int):void");
    }

    public static j01 c(int i, r88 r88Var) {
        long j;
        r88Var.N(i + 12);
        r88Var.O(1);
        d(r88Var);
        r88Var.O(2);
        int A = r88Var.A();
        if ((A & 128) != 0) {
            r88Var.O(2);
        }
        if ((A & 64) != 0) {
            r88Var.O(r88Var.A());
        }
        if ((A & 32) != 0) {
            r88Var.O(2);
        }
        r88Var.O(1);
        d(r88Var);
        String e = xn7.e(r88Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            r88Var.O(4);
            long C = r88Var.C();
            long C2 = r88Var.C();
            r88Var.O(1);
            int d = d(r88Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            r88Var.k(0, d, bArr);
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

    public static int d(r88 r88Var) {
        int A = r88Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = r88Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.on7 f(defpackage.lp7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.f(lp7):on7");
    }

    public static tp7 g(r88 r88Var) {
        long u;
        long u2;
        r88Var.N(8);
        if (e(r88Var.m()) == 0) {
            u = r88Var.C();
            u2 = r88Var.C();
        } else {
            u = r88Var.u();
            u2 = r88Var.u();
        }
        return new tp7(u, u2, r88Var.C());
    }

    public static Pair h(r88 r88Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        yze yzeVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = r88Var.b;
        while (i5 - i < i2) {
            r88Var.N(i5);
            int m = r88Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            eoh.a("childAtomSize must be positive", z);
            if (r88Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    r88Var.N(i6);
                    int m2 = r88Var.m();
                    int m3 = r88Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(r88Var.m());
                    } else if (m3 == 1935894637) {
                        r88Var.O(4);
                        str = r88Var.y(4, StandardCharsets.UTF_8);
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
                    eoh.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    eoh.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            r88Var.N(i9);
                            int m4 = r88Var.m();
                            if (r88Var.m() == 1952804451) {
                                int e = e(r88Var.m());
                                r88Var.O(1);
                                if (e == 0) {
                                    r88Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = r88Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (r88Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = r88Var.A();
                                byte[] bArr2 = new byte[16];
                                r88Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = r88Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    r88Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                yzeVar = new yze(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            yzeVar = null;
                            break;
                        }
                    }
                    if (yzeVar != null) {
                        z5 = true;
                    }
                    eoh.a("tenc atom is mandatory", z5);
                    String str2 = lbf.a;
                    create = Pair.create(num, yzeVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.l01 i(defpackage.r88 r62, defpackage.o01 r63, java.lang.String r64, defpackage.xu3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.i(r88, o01, java.lang.String, xu3, boolean):l01");
    }

    public static java.util.ArrayList j(defpackage.lp7 r58, defpackage.wz4 r59, long r60, defpackage.xu3 r62, boolean r63, boolean r64, defpackage.hx4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.j(lp7, wz4, long, xu3, boolean, boolean, hx4, boolean):java.util.ArrayList");
    }

    public static defpackage.on7 k(defpackage.mp7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.k(mp7, boolean):on7");
    }
}
