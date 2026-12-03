package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ti8 implements xj7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ti8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ti8 d(c38 c38Var) {
        int m = c38Var.m();
        String n = ik7.n(c38Var.y(c38Var.m(), StandardCharsets.US_ASCII));
        String y = c38Var.y(c38Var.m(), StandardCharsets.UTF_8);
        int m2 = c38Var.m();
        int m3 = c38Var.m();
        int m4 = c38Var.m();
        int m5 = c38Var.m();
        int m6 = c38Var.m();
        byte[] bArr = new byte[m6];
        c38Var.k(0, m6, bArr);
        return new ti8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final cr4 a() {
        return null;
    }

    @Override
    public final void b(hx6 hx6Var) {
        hx6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ti8.class == obj.getClass()) {
                ti8 ti8Var = (ti8) obj;
                if (this.a == ti8Var.a && this.b.equals(ti8Var.b) && this.c.equals(ti8Var.c) && this.d == ti8Var.d && this.e == ti8Var.e && this.f == ti8Var.f && this.g == ti8Var.g && Arrays.equals(this.h, ti8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((wt2.j(wt2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
