package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class d01 {
    public static final byte[] a;

    static {
        String str = dkc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(r48 r48Var) {
        int i = r48Var.b;
        r48Var.O(4);
        if (r48Var.m() != 1751411826) {
            i += 4;
        }
        r48Var.N(i);
    }

    public static void b(defpackage.r48 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.ot3 r55, defpackage.zz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.b(r48, int, int, int, int, java.lang.String, boolean, ot3, zz0, int):void");
    }

    public static xz0 c(int i, r48 r48Var) {
        long j;
        r48Var.N(i + 12);
        r48Var.O(1);
        d(r48Var);
        r48Var.O(2);
        int A = r48Var.A();
        if ((A & 128) != 0) {
            r48Var.O(2);
        }
        if ((A & 64) != 0) {
            r48Var.O(r48Var.A());
        }
        if ((A & 32) != 0) {
            r48Var.O(2);
        }
        r48Var.O(1);
        d(r48Var);
        String e = al7.e(r48Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            r48Var.O(4);
            long C = r48Var.C();
            long C2 = r48Var.C();
            r48Var.O(1);
            int d = d(r48Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            r48Var.k(0, d, bArr);
            if (j2 <= 0) {
                j2 = -1;
            }
            if (C > 0) {
                j = C;
            } else {
                j = -1;
            }
            return new xz0(e, bArr, j2, j);
        }
        return new xz0(e, null, -1L, -1L);
    }

    public static int d(r48 r48Var) {
        int A = r48Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = r48Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.rk7 f(defpackage.om7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.f(om7):rk7");
    }

    public static um7 g(r48 r48Var) {
        long u;
        long u2;
        r48Var.N(8);
        if (e(r48Var.m()) == 0) {
            u = r48Var.C();
            u2 = r48Var.C();
        } else {
            u = r48Var.u();
            u2 = r48Var.u();
        }
        return new um7(u, u2, r48Var.C());
    }

    public static Pair h(r48 r48Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        j9c j9cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = r48Var.b;
        while (i5 - i < i2) {
            r48Var.N(i5);
            int m = r48Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            kte.a("childAtomSize must be positive", z);
            if (r48Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    r48Var.N(i6);
                    int m2 = r48Var.m();
                    int m3 = r48Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(r48Var.m());
                    } else if (m3 == 1935894637) {
                        r48Var.O(4);
                        str = r48Var.y(4, StandardCharsets.UTF_8);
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
                    kte.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kte.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            r48Var.N(i9);
                            int m4 = r48Var.m();
                            if (r48Var.m() == 1952804451) {
                                int e = e(r48Var.m());
                                r48Var.O(1);
                                if (e == 0) {
                                    r48Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = r48Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (r48Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = r48Var.A();
                                byte[] bArr2 = new byte[16];
                                r48Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = r48Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    r48Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                j9cVar = new j9c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            j9cVar = null;
                            break;
                        }
                    }
                    if (j9cVar != null) {
                        z5 = true;
                    }
                    kte.a("tenc atom is mandatory", z5);
                    String str2 = dkc.a;
                    create = Pair.create(num, j9cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.zz0 i(defpackage.r48 r62, defpackage.b01 r63, java.lang.String r64, defpackage.ot3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.i(r48, b01, java.lang.String, ot3, boolean):zz0");
    }

    public static java.util.ArrayList j(defpackage.om7 r58, defpackage.by4 r59, long r60, defpackage.ot3 r62, boolean r63, boolean r64, defpackage.kv4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.j(om7, by4, long, ot3, boolean, boolean, kv4, boolean):java.util.ArrayList");
    }

    public static defpackage.rk7 k(defpackage.pm7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.k(pm7, boolean):rk7");
    }
}
