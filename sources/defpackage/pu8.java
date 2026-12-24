package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class pu8 implements ot7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public pu8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static pu8 d(ye8 ye8Var) {
        int m = ye8Var.m();
        String n = zt7.n(ye8Var.y(ye8Var.m(), StandardCharsets.US_ASCII));
        String y = ye8Var.y(ye8Var.m(), StandardCharsets.UTF_8);
        int m2 = ye8Var.m();
        int m3 = ye8Var.m();
        int m4 = ye8Var.m();
        int m5 = ye8Var.m();
        int m6 = ye8Var.m();
        byte[] bArr = new byte[m6];
        ye8Var.k(0, m6, bArr);
        return new pu8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final ix4 a() {
        return null;
    }

    @Override
    public final void b(y67 y67Var) {
        y67Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pu8.class == obj.getClass()) {
                pu8 pu8Var = (pu8) obj;
                if (this.a == pu8Var.a && this.b.equals(pu8Var.b) && this.c.equals(pu8Var.c) && this.d == pu8Var.d && this.e == pu8Var.e && this.f == pu8Var.f && this.g == pu8Var.g && Arrays.equals(this.h, pu8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((ax2.k(ax2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
