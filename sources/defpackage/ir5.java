package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
public final class ir5 extends c8f {
    public static final pb5 b = new pb5((byte) 2);
    public static final pb5 c = new pb5((byte) 3);
    public final gr5 a;

    public ir5(gr5 gr5Var) {
        this.a = gr5Var;
    }

    public static ip d(o58 o58Var, int i, int i2) {
        int v;
        String str;
        byte[] copyOfRange;
        int A = o58Var.A();
        Charset s = s(A);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        o58Var.k(0, i3, bArr);
        if (i2 == 2) {
            str = "image/" + m0e.c(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            v = 2;
        } else {
            v = v(0, bArr);
            String c2 = m0e.c(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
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
            copyOfRange = nkc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r, i3);
        }
        return new ip(i4, str, str2, copyOfRange);
    }

    public static bl1 e(o58 o58Var, int i, int i2, boolean z, int i3, gr5 gr5Var) {
        long j;
        int i4 = o58Var.b;
        int v = v(i4, o58Var.a);
        String str = new String(o58Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        o58Var.N(v + 1);
        int m = o58Var.m();
        int m2 = o58Var.m();
        if (m > m2) {
            return null;
        }
        long C = o58Var.C();
        if (C == 4294967295L) {
            C = -1;
        }
        long C2 = o58Var.C();
        if (C2 == 4294967295L) {
            j = -1;
        } else {
            j = C2;
        }
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (o58Var.b < i5) {
            jr5 h = h(i2, o58Var, z, i3, gr5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new bl1(str, m, m2, C, j, (jr5[]) arrayList.toArray(new jr5[0]));
    }

    public static dl1 f(o58 o58Var, int i, int i2, boolean z, int i3, gr5 gr5Var) {
        boolean z2;
        boolean z3;
        int i4 = o58Var.b;
        int v = v(i4, o58Var.a);
        String str = new String(o58Var.a, i4, v - i4, StandardCharsets.ISO_8859_1);
        o58Var.N(v + 1);
        int A = o58Var.A();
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
        int A2 = o58Var.A();
        String[] strArr = new String[A2];
        for (int i5 = 0; i5 < A2; i5++) {
            int i6 = o58Var.b;
            int v2 = v(i6, o58Var.a);
            strArr[i5] = new String(o58Var.a, i6, v2 - i6, StandardCharsets.ISO_8859_1);
            o58Var.N(v2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (o58Var.b < i7) {
            jr5 h = h(i2, o58Var, z, i3, gr5Var);
            if (h != null) {
                arrayList.add(h);
            }
        }
        return new dl1(str, z2, z3, strArr, (jr5[]) arrayList.toArray(new jr5[0]));
    }

    public static dp2 g(int i, o58 o58Var) {
        if (i < 4) {
            return null;
        }
        int A = o58Var.A();
        Charset s = s(A);
        byte[] bArr = new byte[3];
        o58Var.k(0, 3, bArr);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        o58Var.k(0, i2, bArr2);
        int u = u(0, A, bArr2);
        String str2 = new String(bArr2, 0, u, s);
        int r = r(A) + u;
        return new dp2(str, str2, l(bArr2, r, u(r, A, bArr2), s));
    }

    public static defpackage.jr5 h(int r19, defpackage.o58 r20, boolean r21, int r22, defpackage.gr5 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir5.h(int, o58, boolean, int, gr5):jr5");
    }

    public static oy4 i(int i, o58 o58Var) {
        byte[] copyOfRange;
        int A = o58Var.A();
        Charset s = s(A);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o58Var.k(0, i2, bArr);
        int v = v(0, bArr);
        String n = tl7.n(new String(bArr, 0, v, StandardCharsets.ISO_8859_1));
        int i3 = v + 1;
        int u = u(i3, A, bArr);
        String l = l(bArr, i3, u, s);
        int r = r(A) + u;
        int u2 = u(r, A, bArr);
        String l2 = l(bArr, r, u2, s);
        int r2 = r(A) + u2;
        if (i2 <= r2) {
            copyOfRange = nkc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, r2, i2);
        }
        return new oy4(n, copyOfRange, l, l2);
    }

    public static cm7 j(int i, o58 o58Var) {
        int H = o58Var.H();
        int D = o58Var.D();
        int D2 = o58Var.D();
        int A = o58Var.A();
        int A2 = o58Var.A();
        jf1 jf1Var = new jf1();
        jf1Var.k(o58Var);
        int i2 = ((i - 10) << 3) / (A + A2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int f = jf1Var.f(A);
            int f2 = jf1Var.f(A2);
            iArr[i3] = f;
            iArr2[i3] = f2;
        }
        return new cm7(H, D, D2, iArr, iArr2);
    }

    public static su8 k(int i, o58 o58Var) {
        byte[] copyOfRange;
        byte[] bArr = new byte[i];
        o58Var.k(0, i, bArr);
        int v = v(0, bArr);
        String str = new String(bArr, 0, v, StandardCharsets.ISO_8859_1);
        int i2 = v + 1;
        if (i <= i2) {
            copyOfRange = nkc.b;
        } else {
            copyOfRange = Arrays.copyOfRange(bArr, i2, i);
        }
        return new su8(str, copyOfRange);
    }

    public static String l(byte[] bArr, int i, int i2, Charset charset) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, charset);
        }
        return "";
    }

    public static stb m(int i, o58 o58Var, String str) {
        if (i < 1) {
            return null;
        }
        int A = o58Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o58Var.k(0, i2, bArr);
        return new stb(str, null, n(A, 0, bArr));
    }

    public static dh9 n(int i, int i2, byte[] bArr) {
        if (i2 >= bArr.length) {
            return bu5.u("");
        }
        yt5 p = bu5.p();
        int u = u(i2, i, bArr);
        while (i2 < u) {
            p.c(new String(bArr, i2, u - i2, s(i)));
            i2 = r(i) + u;
            u = u(i2, i, bArr);
        }
        dh9 f = p.f();
        if (f.isEmpty()) {
            return bu5.u("");
        }
        return f;
    }

    public static stb o(int i, o58 o58Var) {
        if (i < 1) {
            return null;
        }
        int A = o58Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o58Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        return new stb("TXXX", new String(bArr, 0, u, s(A)), n(A, r(A) + u, bArr));
    }

    public static xic p(int i, o58 o58Var, String str) {
        byte[] bArr = new byte[i];
        o58Var.k(0, i, bArr);
        return new xic(str, null, new String(bArr, 0, v(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static xic q(int i, o58 o58Var) {
        if (i < 1) {
            return null;
        }
        int A = o58Var.A();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o58Var.k(0, i2, bArr);
        int u = u(0, A, bArr);
        String str = new String(bArr, 0, u, s(A));
        int r = r(A) + u;
        return new xic("WXXX", str, l(bArr, r, v(r, bArr), StandardCharsets.ISO_8859_1));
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

    public static int w(int i, o58 o58Var) {
        byte[] bArr = o58Var.a;
        int i2 = o58Var.b;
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

    public static boolean x(defpackage.o58 r18, int r19, int r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir5.x(o58, int, int, boolean):boolean");
    }

    @Override
    public final kl7 b(ml7 ml7Var, ByteBuffer byteBuffer) {
        return c(byteBuffer.limit(), byteBuffer.array());
    }

    public final defpackage.kl7 c(int r13, byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir5.c(int, byte[]):kl7");
    }
}
