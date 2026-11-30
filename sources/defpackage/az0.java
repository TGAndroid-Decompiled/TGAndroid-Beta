package defpackage;

import android.util.Pair;
import java.nio.charset.StandardCharsets;
public abstract class az0 {
    public static final byte[] a;

    static {
        String str = xec.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(b08 b08Var) {
        int i = b08Var.b;
        b08Var.O(4);
        if (b08Var.m() != 1751411826) {
            i += 4;
        }
        b08Var.N(i);
    }

    public static void b(defpackage.b08 r48, int r49, int r50, int r51, int r52, java.lang.String r53, boolean r54, defpackage.rr3 r55, defpackage.wy0 r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.b(b08, int, int, int, int, java.lang.String, boolean, rr3, wy0, int):void");
    }

    public static uy0 c(int i, b08 b08Var) {
        long j;
        b08Var.N(i + 12);
        b08Var.O(1);
        d(b08Var);
        b08Var.O(2);
        int A = b08Var.A();
        if ((A & 128) != 0) {
            b08Var.O(2);
        }
        if ((A & 64) != 0) {
            b08Var.O(b08Var.A());
        }
        if ((A & 32) != 0) {
            b08Var.O(2);
        }
        b08Var.O(1);
        d(b08Var);
        String e = lh7.e(b08Var.A());
        if (!"audio/mpeg".equals(e) && !"audio/vnd.dts".equals(e) && !"audio/vnd.dts.hd".equals(e)) {
            b08Var.O(4);
            long C = b08Var.C();
            long C2 = b08Var.C();
            b08Var.O(1);
            int d = d(b08Var);
            long j2 = C2;
            byte[] bArr = new byte[d];
            b08Var.k(0, d, bArr);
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

    public static int d(b08 b08Var) {
        int A = b08Var.A();
        int i = A & 127;
        while ((A & 128) == 128) {
            A = b08Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static defpackage.ch7 f(defpackage.ej7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.f(ej7):ch7");
    }

    public static kj7 g(b08 b08Var) {
        long u;
        long u2;
        b08Var.N(8);
        if (e(b08Var.m()) == 0) {
            u = b08Var.C();
            u2 = b08Var.C();
        } else {
            u = b08Var.u();
            u2 = b08Var.u();
        }
        return new kj7(u, u2, b08Var.C());
    }

    public static Pair h(b08 b08Var, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        Integer num;
        i4c i4cVar;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z4;
        int i5 = b08Var.b;
        while (i5 - i < i2) {
            b08Var.N(i5);
            int m = b08Var.m();
            boolean z5 = false;
            if (m > 0) {
                z = true;
            } else {
                z = false;
            }
            mne.a("childAtomSize must be positive", z);
            if (b08Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    b08Var.N(i6);
                    int m2 = b08Var.m();
                    int m3 = b08Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(b08Var.m());
                    } else if (m3 == 1935894637) {
                        b08Var.O(4);
                        str = b08Var.y(4, StandardCharsets.UTF_8);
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
                    mne.a("frma atom is mandatory", z2);
                    if (i8 != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mne.a("schi atom is mandatory", z3);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 < i7) {
                            b08Var.N(i9);
                            int m4 = b08Var.m();
                            if (b08Var.m() == 1952804451) {
                                int e = e(b08Var.m());
                                b08Var.O(1);
                                if (e == 0) {
                                    b08Var.O(1);
                                    i4 = 0;
                                    i3 = 0;
                                } else {
                                    int A = b08Var.A();
                                    i3 = A & 15;
                                    i4 = (A & 240) >> 4;
                                }
                                if (b08Var.A() == 1) {
                                    num2 = num3;
                                    z4 = true;
                                } else {
                                    num2 = num3;
                                    z4 = false;
                                }
                                int A2 = b08Var.A();
                                byte[] bArr2 = new byte[16];
                                b08Var.k(0, 16, bArr2);
                                if (z4 && A2 == 0) {
                                    int A3 = b08Var.A();
                                    byte[] bArr3 = new byte[A3];
                                    b08Var.k(0, A3, bArr3);
                                    bArr = bArr3;
                                }
                                num = num2;
                                i4cVar = new i4c(z4, str, A2, bArr2, i4, i3, bArr);
                            } else {
                                i9 += m4;
                            }
                        } else {
                            num = num3;
                            i4cVar = null;
                            break;
                        }
                    }
                    if (i4cVar != null) {
                        z5 = true;
                    }
                    mne.a("tenc atom is mandatory", z5);
                    String str2 = xec.a;
                    create = Pair.create(num, i4cVar);
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    public static defpackage.wy0 i(defpackage.b08 r62, defpackage.yy0 r63, java.lang.String r64, defpackage.rr3 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.i(b08, yy0, java.lang.String, rr3, boolean):wy0");
    }

    public static java.util.ArrayList j(defpackage.ej7 r58, defpackage.av4 r59, long r60, defpackage.rr3 r62, boolean r63, boolean r64, defpackage.bt4 r65, boolean r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.j(ej7, av4, long, rr3, boolean, boolean, bt4, boolean):java.util.ArrayList");
    }

    public static defpackage.ch7 k(defpackage.fj7 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az0.k(fj7, boolean):ch7");
    }
}
