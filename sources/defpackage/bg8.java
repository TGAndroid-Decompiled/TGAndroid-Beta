package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class bg8 implements wh7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public bg8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static bg8 d(n08 n08Var) {
        int m = n08Var.m();
        String n = hi7.n(n08Var.y(n08Var.m(), StandardCharsets.US_ASCII));
        String y = n08Var.y(n08Var.m(), StandardCharsets.UTF_8);
        int m2 = n08Var.m();
        int m3 = n08Var.m();
        int m4 = n08Var.m();
        int m5 = n08Var.m();
        int m6 = n08Var.m();
        byte[] bArr = new byte[m6];
        n08Var.k(0, m6, bArr);
        return new bg8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final void b(jv6 jv6Var) {
        jv6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bg8.class == obj.getClass()) {
                bg8 bg8Var = (bg8) obj;
                if (this.a == bg8Var.a && this.b.equals(bg8Var.b) && this.c.equals(bg8Var.c) && this.d == bg8Var.d && this.e == bg8Var.e && this.f == bg8Var.f && this.g == bg8Var.g && Arrays.equals(this.h, bg8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((ht2.j(ht2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
