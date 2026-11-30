package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class rf8 implements ah7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public rf8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static rf8 d(b08 b08Var) {
        int m = b08Var.m();
        String n = lh7.n(b08Var.y(b08Var.m(), StandardCharsets.US_ASCII));
        String y = b08Var.y(b08Var.m(), StandardCharsets.UTF_8);
        int m2 = b08Var.m();
        int m3 = b08Var.m();
        int m4 = b08Var.m();
        int m5 = b08Var.m();
        int m6 = b08Var.m();
        byte[] bArr = new byte[m6];
        b08Var.k(0, m6, bArr);
        return new rf8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final ip4 a() {
        return null;
    }

    @Override
    public final void b(pu6 pu6Var) {
        pu6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && rf8.class == obj.getClass()) {
                rf8 rf8Var = (rf8) obj;
                if (this.a == rf8Var.a && this.b.equals(rf8Var.b) && this.c.equals(rf8Var.c) && this.d == rf8Var.d && this.e == rf8Var.e && this.f == rf8Var.f && this.g == rf8Var.g && Arrays.equals(this.h, rf8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((ks2.j(ks2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
