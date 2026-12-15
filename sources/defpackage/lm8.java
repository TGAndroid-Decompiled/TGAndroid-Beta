package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class lm8 implements jm7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public lm8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static lm8 d(t68 t68Var) {
        int m = t68Var.m();
        String n = um7.n(t68Var.y(t68Var.m(), StandardCharsets.US_ASCII));
        String y = t68Var.y(t68Var.m(), StandardCharsets.UTF_8);
        int m2 = t68Var.m();
        int m3 = t68Var.m();
        int m4 = t68Var.m();
        int m5 = t68Var.m();
        int m6 = t68Var.m();
        byte[] bArr = new byte[m6];
        t68Var.k(0, m6, bArr);
        return new lm8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final void b(rz6 rz6Var) {
        rz6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lm8.class == obj.getClass()) {
                lm8 lm8Var = (lm8) obj;
                if (this.a == lm8Var.a && this.b.equals(lm8Var.b) && this.c.equals(lm8Var.c) && this.d == lm8Var.d && this.e == lm8Var.e && this.f == lm8Var.f && this.g == lm8Var.g && Arrays.equals(this.h, lm8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((zu2.h(zu2.h((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
