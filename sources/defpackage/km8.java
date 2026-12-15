package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class km8 implements im7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public km8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static km8 d(s68 s68Var) {
        int m = s68Var.m();
        String n = tm7.n(s68Var.y(s68Var.m(), StandardCharsets.US_ASCII));
        String y = s68Var.y(s68Var.m(), StandardCharsets.UTF_8);
        int m2 = s68Var.m();
        int m3 = s68Var.m();
        int m4 = s68Var.m();
        int m5 = s68Var.m();
        int m6 = s68Var.m();
        byte[] bArr = new byte[m6];
        s68Var.k(0, m6, bArr);
        return new km8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final hs4 a() {
        return null;
    }

    @Override
    public final void b(qz6 qz6Var) {
        qz6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && km8.class == obj.getClass()) {
                km8 km8Var = (km8) obj;
                if (this.a == km8Var.a && this.b.equals(km8Var.b) && this.c.equals(km8Var.c) && this.d == km8Var.d && this.e == km8Var.e && this.f == km8Var.f && this.g == km8Var.g && Arrays.equals(this.h, km8Var.h)) {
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
