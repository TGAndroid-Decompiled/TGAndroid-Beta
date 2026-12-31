package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class f01 {
    public static final byte[] a;

    static {
        String str = pjf.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(h48 h48Var) {
        int i = h48Var.b;
        h48Var.O(4);
        if (h48Var.m() != 1751411826) {
            i += 4;
        }
        h48Var.N(i);
    }

    public static void b(defpackage.h48 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.ht3 r55, defpackage.a01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.b(h48, int, int, int, int, java.lang.String, boolean, ht3, a01, int):void");
    }

    public static yz0 c(int i, h48 h48Var) {
        long j;
        h48Var.N(i + 12);
        h48Var.O(1);
        d(h48Var);
        h48Var.O(2);
        int A = h48Var.A();
        if ((A & 128) != 0) {
            h48Var.O(2);
        }
        if ((A & 64) != 0) {
            h48Var.O(h48Var.A());
        }
        if ((A & 32) != 0) {
            h48Var.O(2);
        }
        h48Var.O(1);
        d(h48Var);
        String e = rj7.e(h48Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            h48Var.O(4);
            long C = h48Var.C();
            long C2 = h48Var.C();
            h48Var.O(1);
            int d = d(h48Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            h48Var.k(0, d, bArr);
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

    public static int d(h48 h48Var) {
        int A = h48Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = h48Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.ij7 f(defpackage.fl7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.f(fl7):ij7");
    }

    public static nl7 g(h48 h48Var) {
        long u;
        long u2;
        h48Var.N(8);
        if (e(h48Var.m()) == 0) {
            u = h48Var.C();
            u2 = h48Var.C();
        } else {
            u = h48Var.u();
            u2 = h48Var.u();
        }
        return new nl7(u, u2, h48Var.C());
    }

    public static Pair h(h48 h48Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        g8f g8fVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = h48Var.b;
        while (i5 - i < i2) {
            h48Var.N(i5);
            int m = h48Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            lwh.a("childAtomSize must be positive", z);
            if (h48Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    h48Var.N(i6);
                    int m2 = h48Var.m();
                    int m3 = h48Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(h48Var.m());
                    } else if (m3 == 1935894637) {
                        h48Var.O(4);
                        str = h48Var.y(4, StandardCharsets.UTF_8);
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
                    lwh.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    lwh.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            h48Var.N(i9);
                            int m4 = h48Var.m();
                            if (h48Var.m() == 1952804451) {
                                int e = e(h48Var.m());
                                h48Var.O(1);
                                if (e == 0) {
                                    h48Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = h48Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (h48Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = h48Var.A();
                                byte[] bArr2 = new byte[16];
                                h48Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = h48Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    h48Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                g8fVar = new g8f(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            g8fVar = null;
                            break;
                        }
                    }
                    if (g8fVar != null) {
                        z5 = true;
                    }
                    lwh.a("tenc atom is mandatory", z5);
                    String str2 = pjf.a;
                    create = Pair.create(num, g8fVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.a01 i(defpackage.h48 r62, defpackage.d01 r63, java.lang.String r64, defpackage.ht3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.i(h48, d01, java.lang.String, ht3, boolean):a01");
    }

    public static java.util.ArrayList j(defpackage.fl7 r58, defpackage.gx4 r59, long r60, defpackage.ht3 r62, boolean r63, boolean r64, defpackage.ru4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.j(fl7, gx4, long, ht3, boolean, boolean, ru4, boolean):java.util.ArrayList");
    }

    public static defpackage.ij7 k(defpackage.gl7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f01.k(gl7, boolean):ij7");
    }
}
