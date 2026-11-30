package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class az0 {
    public static final byte[] a;

    static {
        String str = egc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(i18 i18Var) {
        int i = i18Var.b;
        i18Var.O(4);
        if (i18Var.m() != 1751411826) {
            i += 4;
        }
        i18Var.N(i);
    }

    public static void b(defpackage.i18 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.ur3 r55, defpackage.wy0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.b(i18, int, int, int, int, java.lang.String, boolean, ur3, wy0, int):void");
    }

    public static uy0 c(int i, i18 i18Var) {
        long j;
        i18Var.N(i + 12);
        i18Var.O(1);
        d(i18Var);
        i18Var.O(2);
        int A = i18Var.A();
        if ((A & 128) != 0) {
            i18Var.O(2);
        }
        if ((A & 64) != 0) {
            i18Var.O(i18Var.A());
        }
        if ((A & 32) != 0) {
            i18Var.O(2);
        }
        i18Var.O(1);
        d(i18Var);
        String e = oi7.e(i18Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            i18Var.O(4);
            long C = i18Var.C();
            long C2 = i18Var.C();
            i18Var.O(1);
            int d = d(i18Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            i18Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new uy0(e, bArr, j2, j);
        }
        return new uy0(e, null, -1L, -1L);
    }

    public static int d(i18 i18Var) {
        int A = i18Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = i18Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.fi7 f(defpackage.gk7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.f(gk7):fi7");
    }

    public static mk7 g(i18 i18Var) {
        long u;
        long u2;
        i18Var.N(8);
        if (e(i18Var.m()) == 0) {
            u = i18Var.C();
            u2 = i18Var.C();
        } else {
            u = i18Var.u();
            u2 = i18Var.u();
        }
        return new mk7(u, u2, i18Var.C());
    }

    public static Pair h(i18 i18Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        p5c p5cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = i18Var.b;
        while (i5 - i < i2) {
            i18Var.N(i5);
            int m = i18Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            kpe.a("childAtomSize must be positive", z);
            if (i18Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    i18Var.N(i6);
                    int m2 = i18Var.m();
                    int m3 = i18Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(i18Var.m());
                    } else if (m3 == 1935894637) {
                        i18Var.O(4);
                        str = i18Var.y(4, StandardCharsets.UTF_8);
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
                    kpe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kpe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            i18Var.N(i9);
                            int m4 = i18Var.m();
                            if (i18Var.m() == 1952804451) {
                                int e = e(i18Var.m());
                                i18Var.O(1);
                                if (e == 0) {
                                    i18Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = i18Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (i18Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = i18Var.A();
                                byte[] bArr2 = new byte[16];
                                i18Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = i18Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    i18Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                p5cVar = new p5c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            p5cVar = null;
                            break;
                        }
                    }
                    if (p5cVar != null) {
                        z5 = true;
                    }
                    kpe.a("tenc atom is mandatory", z5);
                    String str2 = egc.a;
                    create = Pair.create(num, p5cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.wy0 i(defpackage.i18 r65, defpackage.yy0 r66, java.lang.String r67, defpackage.ur3 r68, boolean r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.i(i18, yy0, java.lang.String, ur3, boolean):wy0");
    }

    public static java.util.ArrayList j(defpackage.gk7 r58, defpackage.vv4 r59, long r60, defpackage.ur3 r62, boolean r63, boolean r64, defpackage.gt4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.j(gk7, vv4, long, ur3, boolean, boolean, gt4, boolean):java.util.ArrayList");
    }

    public static defpackage.fi7 k(defpackage.hk7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.k(hk7, boolean):fi7");
    }
}
