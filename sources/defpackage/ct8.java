package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ct8 implements cs7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ct8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ct8 d(jd8 jd8Var) {
        int m = jd8Var.m();
        String n = ns7.n(jd8Var.y(jd8Var.m(), StandardCharsets.US_ASCII));
        String y = jd8Var.y(jd8Var.m(), StandardCharsets.UTF_8);
        int m2 = jd8Var.m();
        int m3 = jd8Var.m();
        int m4 = jd8Var.m();
        int m5 = jd8Var.m();
        int m6 = jd8Var.m();
        byte[] bArr = new byte[m6];
        jd8Var.k(0, m6, bArr);
        return new ct8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final void b(m57 m57Var) {
        m57Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ct8.class == obj.getClass()) {
                ct8 ct8Var = (ct8) obj;
                if (this.a == ct8Var.a && this.b.equals(ct8Var.b) && this.c.equals(ct8Var.c) && this.d == ct8Var.d && this.e == ct8Var.e && this.f == ct8Var.f && this.g == ct8Var.g && Arrays.equals(this.h, ct8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((xv2.k(xv2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
