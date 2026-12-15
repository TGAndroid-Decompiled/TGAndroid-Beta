package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class hm8 implements fm7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public hm8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static hm8 d(p68 p68Var) {
        int m = p68Var.m();
        String n = qm7.n(p68Var.y(p68Var.m(), StandardCharsets.US_ASCII));
        String y = p68Var.y(p68Var.m(), StandardCharsets.UTF_8);
        int m2 = p68Var.m();
        int m3 = p68Var.m();
        int m4 = p68Var.m();
        int m5 = p68Var.m();
        int m6 = p68Var.m();
        byte[] bArr = new byte[m6];
        p68Var.k(0, m6, bArr);
        return new hm8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final fs4 a() {
        return null;
    }

    @Override
    public final void b(nz6 nz6Var) {
        nz6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && hm8.class == obj.getClass()) {
                hm8 hm8Var = (hm8) obj;
                if (this.a == hm8Var.a && this.b.equals(hm8Var.b) && this.c.equals(hm8Var.c) && this.d == hm8Var.d && this.e == hm8Var.e && this.f == hm8Var.f && this.g == hm8Var.g && Arrays.equals(this.h, hm8Var.h)) {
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
