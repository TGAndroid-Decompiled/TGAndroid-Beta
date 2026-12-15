package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class i01 {
    public static final byte[] a;

    static {
        String str = smc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(v68 v68Var) {
        int i = v68Var.b;
        v68Var.O(4);
        if (v68Var.m() != 1751411826) {
            i += 4;
        }
        v68Var.N(i);
    }

    public static void b(defpackage.v68 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.hu3 r55, defpackage.e01 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.b(v68, int, int, int, int, java.lang.String, boolean, hu3, e01, int):void");
    }

    public static c01 c(int i, v68 v68Var) {
        long j;
        v68Var.N(i + 12);
        v68Var.O(1);
        d(v68Var);
        v68Var.O(2);
        int A = v68Var.A();
        if ((A & 128) != 0) {
            v68Var.O(2);
        }
        if ((A & 64) != 0) {
            v68Var.O(v68Var.A());
        }
        if ((A & 32) != 0) {
            v68Var.O(2);
        }
        v68Var.O(1);
        d(v68Var);
        String e = wm7.e(v68Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            v68Var.O(4);
            long C = v68Var.C();
            long C2 = v68Var.C();
            v68Var.O(1);
            int d = d(v68Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            v68Var.k(0, d, bArr);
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

    public static int d(v68 v68Var) {
        int A = v68Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = v68Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.nm7 f(defpackage.ko7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.f(ko7):nm7");
    }

    public static qo7 g(v68 v68Var) {
        long u;
        long u2;
        v68Var.N(8);
        if (e(v68Var.m()) == 0) {
            u = v68Var.C();
            u2 = v68Var.C();
        } else {
            u = v68Var.u();
            u2 = v68Var.u();
        }
        return new qo7(u, u2, v68Var.C());
    }

    public static Pair h(v68 v68Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        bcc bccVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = v68Var.b;
        while (i5 - i < i2) {
            v68Var.N(i5);
            int m = v68Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            hwe.a("childAtomSize must be positive", z);
            if (v68Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    v68Var.N(i6);
                    int m2 = v68Var.m();
                    int m3 = v68Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(v68Var.m());
                    } else if (m3 == 1935894637) {
                        v68Var.O(4);
                        str = v68Var.y(4, StandardCharsets.UTF_8);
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
                    hwe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hwe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            v68Var.N(i9);
                            int m4 = v68Var.m();
                            if (v68Var.m() == 1952804451) {
                                int e = e(v68Var.m());
                                v68Var.O(1);
                                if (e == 0) {
                                    v68Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = v68Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (v68Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = v68Var.A();
                                byte[] bArr2 = new byte[16];
                                v68Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = v68Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    v68Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                bccVar = new bcc(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            bccVar = null;
                            break;
                        }
                    }
                    if (bccVar != null) {
                        z5 = true;
                    }
                    hwe.a("tenc atom is mandatory", z5);
                    String str2 = smc.a;
                    create = Pair.create(num, bccVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.e01 i(defpackage.v68 r66, defpackage.g01 r67, java.lang.String r68, defpackage.hu3 r69, boolean r70) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.i(v68, g01, java.lang.String, hu3, boolean):e01");
    }

    public static java.util.ArrayList j(defpackage.ko7 r58, defpackage.wy4 r59, long r60, defpackage.hu3 r62, boolean r63, boolean r64, defpackage.fw4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.j(ko7, wy4, long, hu3, boolean, boolean, fw4, boolean):java.util.ArrayList");
    }

    public static defpackage.nm7 k(defpackage.lo7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.k(lo7, boolean):nm7");
    }
}
