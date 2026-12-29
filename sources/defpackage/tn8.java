package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class tn8 implements mn7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public tn8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static tn8 d(r88 r88Var) {
        int m = r88Var.m();
        String n = xn7.n(r88Var.y(r88Var.m(), StandardCharsets.US_ASCII));
        String y = r88Var.y(r88Var.m(), StandardCharsets.UTF_8);
        int m2 = r88Var.m();
        int m3 = r88Var.m();
        int m4 = r88Var.m();
        int m5 = r88Var.m();
        int m6 = r88Var.m();
        byte[] bArr = new byte[m6];
        r88Var.k(0, m6, bArr);
        return new tn8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final et4 a() {
        return null;
    }

    @Override
    public final void b(a17 a17Var) {
        a17Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && tn8.class == obj.getClass()) {
                tn8 tn8Var = (tn8) obj;
                if (this.a == tn8Var.a && this.b.equals(tn8Var.b) && this.c.equals(tn8Var.c) && this.d == tn8Var.d && this.e == tn8Var.e && this.f == tn8Var.f && this.g == tn8Var.g && Arrays.equals(this.h, tn8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((eu2.k(eu2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
