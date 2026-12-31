package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
public final class ep5 extends k9i {
    public static final c85 b = new c85((byte) 6);
    public static final c85 c = new c85((byte) 7);
    public final cp5 a;

    public ep5(cp5 cp5Var) {
        this.a = cp5Var;
    }

    public static xp d(h48 h48Var, int i, int i2) {
        int v;
        String str;
        byte[] copyOfRange;
        int A = h48Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        h48Var.k(0, i3, bArr);
        if (i2 == 2) {
            str = "image/" + r1h.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = r1h.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
            if (c2.indexOf(47) == -1) {
                str = "image/".concat(c2);
            } else {
                str = c2;
            }
        }
        int i4 = bArr[v + 1] & 255;
        int i5 = v + 2;
        int u = u(i5, A, bArr);
        String str2 = new String(bArr, i5, u - i5, s);
        int r = r(A) + u;
        if (i3 <= r) {
            copyOfRange = pjf.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r, i3);
        }
        return new xp(i4, str, str2, copyOfRange);
    }

    public static pk1 e(h48 h48Var, int i, int i2, boolean z, int i3, cp5 cp5Var) {
        long j;
        int i4 = h48Var.b;
        int v = v(i4, h48Var.a);
        String str = new String(h48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        h48Var.N(v + 1);
        int m = h48Var.m();
        int m2 = h48Var.m();
        if (m > m2) {
            return null;
        }
        long C = h48Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = h48Var.C();
        if (C2 == 4294967295L) {
            j = -1;
        } else {
            j = C2;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (h48Var.b < i5) {
            fp5 h = h(i2, h48Var, z, i3, cp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new pk1(str, m, m2, C, j, (fp5[]) arrayList.toArray(new fp5[0]));
    }

    public static rk1 f(h48 h48Var, int i, int i2, boolean z, int i3, cp5 cp5Var) {
        boolean z2;
        boolean z3;
        int i4 = h48Var.b;
        int v = v(i4, h48Var.a);
        String str = new String(h48Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        h48Var.N(v + 1);
        int A = h48Var.A();
        if ((A & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((A & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int A2 = h48Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = h48Var.b;
            int v2 = v(i6, h48Var.a);
            strArr[i5] = new String(h48Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            h48Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (h48Var.b < i7) {
            fp5 h = h(i2, h48Var, z, i3, cp5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new rk1(str, z2, z3, strArr, (fp5[]) arrayList.toArray(new fp5[0]));
    }

    public static mn2 g(int i, h48 h48Var) {
        if (i < 4) {
            return null;
        }
        int A = h48Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        h48Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        h48Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new mn2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    public static defpackage.fp5 h(int r19, defpackage.h48 r20, boolean r21, int r22, defpackage.cp5 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep5.h(int, h48, boolean, int, cp5):fp5");
    }

    public static rx4 i(int i, h48 h48Var) {
        byte[] copyOfRange;
        int A = h48Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        h48Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = rj7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        if (i2 <= r2) {
            copyOfRange = pjf.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r2, i2);
        }
        return new rx4(n, copyOfRange, l, l2);
    }

    public static ak7 j(int i, h48 h48Var) {
        int H = h48Var.H();
        int D = h48Var.D();
        int D2 = h48Var.D();
        int A = h48Var.A();
        int A2 = h48Var.A();
        af1 af1Var = new af1();
        af1Var.k(h48Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = af1Var.f(A);
            int f2 = af1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new ak7(H, D, D2, iArr, iArr2);
    }

    public static hs8 k(int i, h48 h48Var) {
        byte[] copyOfRange;
        byte[] bArr = new byte[i];
        h48Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        if (i <= i2) {
            copyOfRange = pjf.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, i2, i);
        }
        return new hs8(str, copyOfRange);
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, charset);
        }
        return "";
    }

    public static ise m(int i, h48 h48Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = h48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        h48Var.k(0, i2, bArr);
        return new ise(str, null, n(A, 0, bArr));
    }

    public static wd9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return vr5.u("");
        }
        tr5 p = vr5.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        wd9 g = p.g();
        if (g.isEmpty()) {
            return vr5.u("");
        }
        return g;
    }

    public static ise o(int i, h48 h48Var) {
        if (i < 1) {
            return null;
        }
        int A = h48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        h48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new ise("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static uhf p(int i, h48 h48Var, String str) {
        byte[] bArr = new byte[i];
        h48Var.k(0, i, bArr);
        return new uhf(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static uhf q(int i, h48 h48Var) {
        if (i < 1) {
            return null;
        }
        int A = h48Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        h48Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new uhf("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int r(int i) {
        if (i != 0 && i != 3) {
            return 2;
        }
        return 1;
    }

    public static Charset s(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return StandardCharsets.ISO_8859_1;
                }
                return StandardCharsets.UTF_8;
            }
            return StandardCharsets.UTF_16BE;
        }
        return StandardCharsets.UTF_16;
    }

    public static String t(int i, int i2, int i3, int i4, int i5) {
        if (i == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int u(int i, int i2, byte[] bArr) {
        int v = v(i, bArr);
        if (i2 != 0 && i2 != 3) {
            while (v < bArr.length - 1) {
                if ((v - i) % 2 == 0 && bArr[v + 1] == 0) {
                    return v;
                }
                v = v(v + 1, bArr);
            }
            return bArr.length;
        }
        return v;
    }

    public static int v(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int w(int i, h48 h48Var) {
        byte[] bArr = h48Var.a;
        int i2 = h48Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 < i2 + i) {
                if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                    System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                    i--;
                }
                i3 = i4;
            } else {
                return i;
            }
        }
    }

    public static boolean x(defpackage.h48 r18, int r19, int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep5.x(h48, int, int, boolean):boolean");
    }

    @Override
    public final ij7 b(kj7 kj7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    public final defpackage.ij7 c(int r13, byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep5.c(int, byte[]):ij7");
    }
}
