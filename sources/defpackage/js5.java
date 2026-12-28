package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
public final class js5 extends pxh {
    public static final ua5 b = new ua5((byte) 7);
    public static final ua5 c = new ua5((byte) 8);
    public final hs5 a;

    public js5(hs5 hs5Var) {
        this.a = hs5Var;
    }

    public static vp d(z68 z68Var, int i, int i2) {
        int v;
        String str;
        byte[] copyOfRange;
        int A = z68Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        z68Var.k(0, i3, bArr);
        if (i2 == 2) {
            str = "image/" + iqg.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = iqg.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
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
            copyOfRange = t7f.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r, i3);
        }
        return new vp(i4, str, str2, copyOfRange);
    }

    public static hl1 e(z68 z68Var, int i, int i2, boolean z, int i3, hs5 hs5Var) {
        long j;
        int i4 = z68Var.b;
        int v = v(i4, z68Var.a);
        String str = new String(z68Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        z68Var.N(v + 1);
        int m = z68Var.m();
        int m2 = z68Var.m();
        if (m > m2) {
            return null;
        }
        long C = z68Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = z68Var.C();
        if (C2 == 4294967295L) {
            j = -1;
        } else {
            j = C2;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (z68Var.b < i5) {
            ks5 h = h(i2, z68Var, z, i3, hs5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new hl1(str, m, m2, C, j, (ks5[]) arrayList.toArray(new ks5[0]));
    }

    public static jl1 f(z68 z68Var, int i, int i2, boolean z, int i3, hs5 hs5Var) {
        boolean z2;
        boolean z3;
        int i4 = z68Var.b;
        int v = v(i4, z68Var.a);
        String str = new String(z68Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        z68Var.N(v + 1);
        int A = z68Var.A();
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
        int A2 = z68Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = z68Var.b;
            int v2 = v(i6, z68Var.a);
            strArr[i5] = new String(z68Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            z68Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (z68Var.b < i7) {
            ks5 h = h(i2, z68Var, z, i3, hs5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new jl1(str, z2, z3, strArr, (ks5[]) arrayList.toArray(new ks5[0]));
    }

    public static zo2 g(int i, z68 z68Var) {
        if (i < 4) {
            return null;
        }
        int A = z68Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        z68Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        z68Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new zo2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    public static defpackage.ks5 h(int r19, defpackage.z68 r20, boolean r21, int r22, defpackage.hs5 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js5.h(int, z68, boolean, int, hs5):ks5");
    }

    public static g05 i(int i, z68 z68Var) {
        byte[] copyOfRange;
        int A = z68Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        z68Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = sm7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        if (i2 <= r2) {
            copyOfRange = t7f.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r2, i2);
        }
        return new g05(n, copyOfRange, l, l2);
    }

    public static bn7 j(int i, z68 z68Var) {
        int H = z68Var.H();
        int D = z68Var.D();
        int D2 = z68Var.D();
        int A = z68Var.A();
        int A2 = z68Var.A();
        of1 of1Var = new of1();
        of1Var.k(z68Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = of1Var.f(A);
            int f2 = of1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new bn7(H, D, D2, iArr, iArr2);
    }

    public static mv8 k(int i, z68 z68Var) {
        byte[] copyOfRange;
        byte[] bArr = new byte[i];
        z68Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        if (i <= i2) {
            copyOfRange = t7f.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, i2, i);
        }
        return new mv8(str, copyOfRange);
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, charset);
        }
        return "";
    }

    public static kge m(int i, z68 z68Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = z68Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        z68Var.k(0, i2, bArr);
        return new kge(str, null, n(A, 0, bArr));
    }

    public static oh9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return dv5.u("");
        }
        bv5 p = dv5.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        oh9 g = p.g();
        if (g.isEmpty()) {
            return dv5.u("");
        }
        return g;
    }

    public static kge o(int i, z68 z68Var) {
        if (i < 1) {
            return null;
        }
        int A = z68Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        z68Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new kge("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static w5f p(int i, z68 z68Var, String str) {
        byte[] bArr = new byte[i];
        z68Var.k(0, i, bArr);
        return new w5f(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static w5f q(int i, z68 z68Var) {
        if (i < 1) {
            return null;
        }
        int A = z68Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        z68Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new w5f("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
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

    public static int w(int i, z68 z68Var) {
        byte[] bArr = z68Var.a;
        int i2 = z68Var.b;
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

    public static boolean x(defpackage.z68 r18, int r19, int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js5.x(z68, int, int, boolean):boolean");
    }

    @Override
    public final jm7 b(lm7 lm7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    public final defpackage.jm7 c(int r13, byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js5.c(int, byte[]):jm7");
    }
}
