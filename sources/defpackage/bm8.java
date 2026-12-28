package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class bm8 implements hm7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public bm8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static bm8 d(z68 z68Var) {
        int m = z68Var.m();
        String n = sm7.n(z68Var.y(z68Var.m(), StandardCharsets.US_ASCII));
        String y = z68Var.y(z68Var.m(), StandardCharsets.UTF_8);
        int m2 = z68Var.m();
        int m3 = z68Var.m();
        int m4 = z68Var.m();
        int m5 = z68Var.m();
        int m6 = z68Var.m();
        byte[] bArr = new byte[m6];
        z68Var.k(0, m6, bArr);
        return new bm8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final dt4 a() {
        return null;
    }

    @Override
    public final void b(tz6 tz6Var) {
        tz6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && bm8.class == obj.getClass()) {
                bm8 bm8Var = (bm8) obj;
                if (this.a == bm8Var.a && this.b.equals(bm8Var.b) && this.c.equals(bm8Var.c) && this.d == bm8Var.d && this.e == bm8Var.e && this.f == bm8Var.f && this.g == bm8Var.g && Arrays.equals(this.h, bm8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((du2.k(du2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
