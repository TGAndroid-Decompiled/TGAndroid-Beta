package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class f01 {
    public static final byte[] a;

    static {
        String str = spc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(m88 m88Var) {
        int i = m88Var.b;
        m88Var.O(4);
        if (m88Var.m() != 1751411826) {
            i += 4;
        }
        m88Var.N(i);
    }

    public static void b(defpackage.m88 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.iu3 r55, defpackage.a01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.b(m88, int, int, int, int, java.lang.String, boolean, iu3, a01, int):void");
    }

    public static yz0 c(int i, m88 m88Var) {
        long j;
        m88Var.N(i + 12);
        m88Var.O(1);
        d(m88Var);
        m88Var.O(2);
        int A = m88Var.A();
        if ((A & 128) != 0) {
            m88Var.O(2);
        }
        if ((A & 64) != 0) {
            m88Var.O(m88Var.A());
        }
        if ((A & 32) != 0) {
            m88Var.O(2);
        }
        m88Var.O(1);
        d(m88Var);
        String e = yn7.e(m88Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            m88Var.O(4);
            long C = m88Var.C();
            long C2 = m88Var.C();
            m88Var.O(1);
            int d = d(m88Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            m88Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new yz0(e, bArr, j2, j);
        }
        return new yz0(e, null, -1L, -1L);
    }

    public static int d(m88 m88Var) {
        int A = m88Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = m88Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.pn7 f(defpackage.mp7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.f(mp7):pn7");
    }

    public static sp7 g(m88 m88Var) {
        long u;
        long u2;
        m88Var.N(8);
        if (e(m88Var.m()) == 0) {
            u = m88Var.C();
            u2 = m88Var.C();
        } else {
            u = m88Var.u();
            u2 = m88Var.u();
        }
        return new sp7(u, u2, m88Var.C());
    }

    public static Pair h(m88 m88Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        qec qecVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = m88Var.b;
        while (i5 - i < i2) {
            m88Var.N(i5);
            int m = m88Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            gze.a("childAtomSize must be positive", z);
            if (m88Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    m88Var.N(i6);
                    int m2 = m88Var.m();
                    int m3 = m88Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(m88Var.m());
                    } else if (m3 == 1935894637) {
                        m88Var.O(4);
                        str = m88Var.y(4, StandardCharsets.UTF_8);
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
                    gze.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gze.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            m88Var.N(i9);
                            int m4 = m88Var.m();
                            if (m88Var.m() == 1952804451) {
                                int e = e(m88Var.m());
                                m88Var.O(1);
                                if (e == 0) {
                                    m88Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = m88Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (m88Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = m88Var.A();
                                byte[] bArr2 = new byte[16];
                                m88Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = m88Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    m88Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                qecVar = new qec(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            qecVar = null;
                            break;
                        }
                    }
                    if (qecVar != null) {
                        z5 = true;
                    }
                    gze.a("tenc atom is mandatory", z5);
                    String str2 = spc.a;
                    create = Pair.create(num, qecVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.a01 i(defpackage.m88 r65, defpackage.d01 r66, java.lang.String r67, defpackage.iu3 r68, boolean r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.i(m88, d01, java.lang.String, iu3, boolean):a01");
    }

    public static java.util.ArrayList j(defpackage.mp7 r58, defpackage.az4 r59, long r60, defpackage.iu3 r62, boolean r63, boolean r64, defpackage.kw4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.j(mp7, az4, long, iu3, boolean, boolean, kw4, boolean):java.util.ArrayList");
    }

    public static defpackage.pn7 k(defpackage.np7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.k(np7, boolean):pn7");
    }
}
