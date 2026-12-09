package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ql8 implements vl7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ql8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ql8 d(z58 z58Var) {
        int m = z58Var.m();
        String n = gm7.n(z58Var.y(z58Var.m(), StandardCharsets.US_ASCII));
        String y = z58Var.y(z58Var.m(), StandardCharsets.UTF_8);
        int m2 = z58Var.m();
        int m3 = z58Var.m();
        int m4 = z58Var.m();
        int m5 = z58Var.m();
        int m6 = z58Var.m();
        byte[] bArr = new byte[m6];
        z58Var.k(0, m6, bArr);
        return new ql8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final ur4 a() {
        return null;
    }

    @Override
    public final void b(ez6 ez6Var) {
        ez6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ql8.class == obj.getClass()) {
                ql8 ql8Var = (ql8) obj;
                if (this.a == ql8Var.a && this.b.equals(ql8Var.b) && this.c.equals(ql8Var.c) && this.d == ql8Var.d && this.e == ql8Var.e && this.f == ql8Var.f && this.g == ql8Var.g && Arrays.equals(this.h, ql8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((lu2.i(lu2.i((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
