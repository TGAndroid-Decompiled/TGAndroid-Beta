package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class lz0 {
    public static final byte[] a;

    static {
        String str = jhc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(m28 m28Var) {
        int i = m28Var.b;
        m28Var.O(4);
        if (m28Var.m() != 1751411826) {
            i += 4;
        }
        m28Var.N(i);
    }

    public static void b(defpackage.m28 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.ps3 r55, defpackage.hz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.b(m28, int, int, int, int, java.lang.String, boolean, ps3, hz0, int):void");
    }

    public static fz0 c(int i, m28 m28Var) {
        long j;
        m28Var.N(i + 12);
        m28Var.O(1);
        d(m28Var);
        m28Var.O(2);
        int A = m28Var.A();
        if ((A & 128) != 0) {
            m28Var.O(2);
        }
        if ((A & 64) != 0) {
            m28Var.O(m28Var.A());
        }
        if ((A & 32) != 0) {
            m28Var.O(2);
        }
        m28Var.O(1);
        d(m28Var);
        String e = pj7.e(m28Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            m28Var.O(4);
            long C = m28Var.C();
            long C2 = m28Var.C();
            m28Var.O(1);
            int d = d(m28Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            m28Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new fz0(e, bArr, j2, j);
        }
        return new fz0(e, null, -1L, -1L);
    }

    public static int d(m28 m28Var) {
        int A = m28Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = m28Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.gj7 f(defpackage.hl7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.f(hl7):gj7");
    }

    public static nl7 g(m28 m28Var) {
        long u;
        long u2;
        m28Var.N(8);
        if (e(m28Var.m()) == 0) {
            u = m28Var.C();
            u2 = m28Var.C();
        } else {
            u = m28Var.u();
            u2 = m28Var.u();
        }
        return new nl7(u, u2, m28Var.C());
    }

    public static Pair h(m28 m28Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        u6c u6cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = m28Var.b;
        while (i5 - i < i2) {
            m28Var.N(i5);
            int m = m28Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            qqe.a("childAtomSize must be positive", z);
            if (m28Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    m28Var.N(i6);
                    int m2 = m28Var.m();
                    int m3 = m28Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(m28Var.m());
                    } else if (m3 == 1935894637) {
                        m28Var.O(4);
                        str = m28Var.y(4, StandardCharsets.UTF_8);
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
                    qqe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    qqe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            m28Var.N(i9);
                            int m4 = m28Var.m();
                            if (m28Var.m() == 1952804451) {
                                int e = e(m28Var.m());
                                m28Var.O(1);
                                if (e == 0) {
                                    m28Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = m28Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (m28Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = m28Var.A();
                                byte[] bArr2 = new byte[16];
                                m28Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = m28Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    m28Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                u6cVar = new u6c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            u6cVar = null;
                            break;
                        }
                    }
                    if (u6cVar != null) {
                        z5 = true;
                    }
                    qqe.a("tenc atom is mandatory", z5);
                    String str2 = jhc.a;
                    create = Pair.create(num, u6cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.hz0 i(defpackage.m28 r62, defpackage.jz0 r63, java.lang.String r64, defpackage.ps3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.i(m28, jz0, java.lang.String, ps3, boolean):hz0");
    }

    public static java.util.ArrayList j(defpackage.hl7 r58, defpackage.sw4 r59, long r60, defpackage.ps3 r62, boolean r63, boolean r64, defpackage.du4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.j(hl7, sw4, long, ps3, boolean, boolean, du4, boolean):java.util.ArrayList");
    }

    public static defpackage.gj7 k(defpackage.il7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.k(il7, boolean):gj7");
    }
}
