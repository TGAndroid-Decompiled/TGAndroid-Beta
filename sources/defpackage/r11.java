package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class r11 {
    public static final byte[] a;

    static {
        String str = ghe.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(te8 te8Var) {
        int i = te8Var.b;
        te8Var.O(4);
        if (te8Var.m() != 1751411826) {
            i += 4;
        }
        te8Var.N(i);
    }

    public static void b(defpackage.te8 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.xx3 r55, defpackage.m11 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.b(te8, int, int, int, int, java.lang.String, boolean, xx3, m11, int):void");
    }

    public static k11 c(int i, te8 te8Var) {
        long j;
        te8Var.N(i + 12);
        te8Var.O(1);
        d(te8Var);
        te8Var.O(2);
        int A = te8Var.A();
        if ((A & 128) != 0) {
            te8Var.O(2);
        }
        if ((A & 64) != 0) {
            te8Var.O(te8Var.A());
        }
        if ((A & 32) != 0) {
            te8Var.O(2);
        }
        te8Var.O(1);
        d(te8Var);
        String e = vt7.e(te8Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            te8Var.O(4);
            long C = te8Var.C();
            long C2 = te8Var.C();
            te8Var.O(1);
            int d = d(te8Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            te8Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new k11(e, bArr, j2, j);
        }
        return new k11(e, null, -1L, -1L);
    }

    public static int d(te8 te8Var) {
        int A = te8Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = te8Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.mt7 f(defpackage.jv7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.f(jv7):mt7");
    }

    public static rv7 g(te8 te8Var) {
        long u;
        long u2;
        te8Var.N(8);
        if (e(te8Var.m()) == 0) {
            u = te8Var.C();
            u2 = te8Var.C();
        } else {
            u = te8Var.u();
            u2 = te8Var.u();
        }
        return new rv7(u, u2, te8Var.C());
    }

    public static Pair h(te8 te8Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        t5e t5eVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = te8Var.b;
        while (i5 - i < i2) {
            te8Var.N(i5);
            int m = te8Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            etg.a("childAtomSize must be positive", z);
            if (te8Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    te8Var.N(i6);
                    int m2 = te8Var.m();
                    int m3 = te8Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(te8Var.m());
                    } else if (m3 == 1935894637) {
                        te8Var.O(4);
                        str = te8Var.y(4, StandardCharsets.UTF_8);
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
                    etg.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    etg.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            te8Var.N(i9);
                            int m4 = te8Var.m();
                            if (te8Var.m() == 1952804451) {
                                int e = e(te8Var.m());
                                te8Var.O(1);
                                if (e == 0) {
                                    te8Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = te8Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (te8Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = te8Var.A();
                                byte[] bArr2 = new byte[16];
                                te8Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = te8Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    te8Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                t5eVar = new t5e(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            t5eVar = null;
                            break;
                        }
                    }
                    if (t5eVar != null) {
                        z5 = true;
                    }
                    etg.a("tenc atom is mandatory", z5);
                    String str2 = ghe.a;
                    create = Pair.create(num, t5eVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.m11 i(defpackage.te8 r66, defpackage.p11 r67, java.lang.String r68, defpackage.xx3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.i(te8, p11, java.lang.String, xx3, boolean):m11");
    }

    public static java.util.ArrayList j(defpackage.jv7 r58, defpackage.w35 r59, long r60, defpackage.xx3 r62, boolean r63, boolean r64, defpackage.g15 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.j(jv7, w35, long, xx3, boolean, boolean, g15, boolean):java.util.ArrayList");
    }

    public static defpackage.mt7 k(defpackage.kv7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r11.k(kv7, boolean):mt7");
    }
}
