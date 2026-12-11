package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = nkc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(o58 o58Var) {
        int i = o58Var.b;
        o58Var.O(4);
        if (o58Var.m() != 1751411826) {
            i += 4;
        }
        o58Var.N(i);
    }

    public static void b(defpackage.o58 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.qt3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(o58, int, int, int, int, java.lang.String, boolean, qt3, e01, int):void");
    }

    public static c01 c(int i, o58 o58Var) {
        long j;
        o58Var.N(i + 12);
        o58Var.O(1);
        d(o58Var);
        o58Var.O(2);
        int A = o58Var.A();
        if ((A & 128) != 0) {
            o58Var.O(2);
        }
        if ((A & 64) != 0) {
            o58Var.O(o58Var.A());
        }
        if ((A & 32) != 0) {
            o58Var.O(2);
        }
        o58Var.O(1);
        d(o58Var);
        String e = tl7.e(o58Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            o58Var.O(4);
            long C = o58Var.C();
            long C2 = o58Var.C();
            o58Var.O(1);
            int d = d(o58Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            o58Var.k(0, d, bArr);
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

    public static int d(o58 o58Var) {
        int A = o58Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = o58Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.kl7 f(defpackage.hn7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(hn7):kl7");
    }

    public static nn7 g(o58 o58Var) {
        long u;
        long u2;
        o58Var.N(8);
        if (e(o58Var.m()) == 0) {
            u = o58Var.C();
            u2 = o58Var.C();
        } else {
            u = o58Var.u();
            u2 = o58Var.u();
        }
        return new nn7(u, u2, o58Var.C());
    }

    public static Pair h(o58 o58Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        x9c x9cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = o58Var.b;
        while (i5 - i < i2) {
            o58Var.N(i5);
            int m = o58Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            vte.a("childAtomSize must be positive", z);
            if (o58Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    o58Var.N(i6);
                    int m2 = o58Var.m();
                    int m3 = o58Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(o58Var.m());
                    } else if (m3 == 1935894637) {
                        o58Var.O(4);
                        str = o58Var.y(4, StandardCharsets.UTF_8);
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
                    vte.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vte.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            o58Var.N(i9);
                            int m4 = o58Var.m();
                            if (o58Var.m() == 1952804451) {
                                int e = e(o58Var.m());
                                o58Var.O(1);
                                if (e == 0) {
                                    o58Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = o58Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (o58Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = o58Var.A();
                                byte[] bArr2 = new byte[16];
                                o58Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = o58Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    o58Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                x9cVar = new x9c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            x9cVar = null;
                            break;
                        }
                    }
                    if (x9cVar != null) {
                        z5 = true;
                    }
                    vte.a("tenc atom is mandatory", z5);
                    String str2 = nkc.a;
                    create = Pair.create(num, x9cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.o58 r65, defpackage.g01 r66, java.lang.String r67, defpackage.qt3 r68, boolean r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(o58, g01, java.lang.String, qt3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.hn7 r58, defpackage.dy4 r59, long r60, defpackage.qt3 r62, boolean r63, boolean r64, defpackage.nv4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(hn7, dy4, long, qt3, boolean, boolean, nv4, boolean):java.util.ArrayList");
    }

    public static defpackage.kl7 k(defpackage.in7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(in7, boolean):kl7");
    }
}
