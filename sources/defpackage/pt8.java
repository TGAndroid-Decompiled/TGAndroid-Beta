package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class pt8 implements at7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public pt8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static pt8 d(yd8 yd8Var) {
        int m = yd8Var.m();
        String n = lt7.n(yd8Var.y(yd8Var.m(), StandardCharsets.US_ASCII));
        String y = yd8Var.y(yd8Var.m(), StandardCharsets.UTF_8);
        int m2 = yd8Var.m();
        int m3 = yd8Var.m();
        int m4 = yd8Var.m();
        int m5 = yd8Var.m();
        int m6 = yd8Var.m();
        byte[] bArr = new byte[m6];
        yd8Var.k(0, m6, bArr);
        return new pt8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final gx4 a() {
        return null;
    }

    @Override
    public final void b(j67 j67Var) {
        j67Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pt8.class == obj.getClass()) {
                pt8 pt8Var = (pt8) obj;
                if (this.a == pt8Var.a && this.b.equals(pt8Var.b) && this.c.equals(pt8Var.c) && this.d == pt8Var.d && this.e == pt8Var.e && this.f == pt8Var.f && this.g == pt8Var.g && Arrays.equals(this.h, pt8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((yw2.k(yw2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
