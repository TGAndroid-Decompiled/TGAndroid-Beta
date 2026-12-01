package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class lz0 {
    public static final byte[] a;

    static {
        String str = ghc.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(j28 j28Var) {
        int i = j28Var.b;
        j28Var.O(4);
        if (j28Var.m() != 1751411826) {
            i += 4;
        }
        j28Var.N(i);
    }

    public static void b(defpackage.j28 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.os3 r55, defpackage.hz0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.b(j28, int, int, int, int, java.lang.String, boolean, os3, hz0, int):void");
    }

    public static fz0 c(int i, j28 j28Var) {
        long j;
        j28Var.N(i + 12);
        j28Var.O(1);
        d(j28Var);
        j28Var.O(2);
        int A = j28Var.A();
        if ((A & 128) != 0) {
            j28Var.O(2);
        }
        if ((A & 64) != 0) {
            j28Var.O(j28Var.A());
        }
        if ((A & 32) != 0) {
            j28Var.O(2);
        }
        j28Var.O(1);
        d(j28Var);
        String e = oj7.e(j28Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            j28Var.O(4);
            long C = j28Var.C();
            long C2 = j28Var.C();
            j28Var.O(1);
            int d = d(j28Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            j28Var.k(0, d, bArr);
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

    public static int d(j28 j28Var) {
        int A = j28Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = j28Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.fj7 f(defpackage.gl7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.f(gl7):fj7");
    }

    public static ml7 g(j28 j28Var) {
        long u;
        long u2;
        j28Var.N(8);
        if (e(j28Var.m()) == 0) {
            u = j28Var.C();
            u2 = j28Var.C();
        } else {
            u = j28Var.u();
            u2 = j28Var.u();
        }
        return new ml7(u, u2, j28Var.C());
    }

    public static Pair h(j28 j28Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        r6c r6cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = j28Var.b;
        while (i5 - i < i2) {
            j28Var.N(i5);
            int m = j28Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            nqe.a("childAtomSize must be positive", z);
            if (j28Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    j28Var.N(i6);
                    int m2 = j28Var.m();
                    int m3 = j28Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(j28Var.m());
                    } else if (m3 == 1935894637) {
                        j28Var.O(4);
                        str = j28Var.y(4, StandardCharsets.UTF_8);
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
                    nqe.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    nqe.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            j28Var.N(i9);
                            int m4 = j28Var.m();
                            if (j28Var.m() == 1952804451) {
                                int e = e(j28Var.m());
                                j28Var.O(1);
                                if (e == 0) {
                                    j28Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = j28Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (j28Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = j28Var.A();
                                byte[] bArr2 = new byte[16];
                                j28Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = j28Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    j28Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                r6cVar = new r6c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            r6cVar = null;
                            break;
                        }
                    }
                    if (r6cVar != null) {
                        z5 = true;
                    }
                    nqe.a("tenc atom is mandatory", z5);
                    String str2 = ghc.a;
                    create = Pair.create(num, r6cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.hz0 i(defpackage.j28 r62, defpackage.jz0 r63, java.lang.String r64, defpackage.os3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.i(j28, jz0, java.lang.String, os3, boolean):hz0");
    }

    public static java.util.ArrayList j(defpackage.gl7 r58, defpackage.rw4 r59, long r60, defpackage.os3 r62, boolean r63, boolean r64, defpackage.cu4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.j(gl7, rw4, long, os3, boolean, boolean, cu4, boolean):java.util.ArrayList");
    }

    public static defpackage.fj7 k(defpackage.hl7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz0.k(hl7, boolean):fj7");
    }
}
