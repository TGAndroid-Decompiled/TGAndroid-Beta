package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ai8 implements dj7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ai8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ai8 d(j28 j28Var) {
        int m = j28Var.m();
        String n = oj7.n(j28Var.y(j28Var.m(), StandardCharsets.US_ASCII));
        String y = j28Var.y(j28Var.m(), StandardCharsets.UTF_8);
        int m2 = j28Var.m();
        int m3 = j28Var.m();
        int m4 = j28Var.m();
        int m5 = j28Var.m();
        int m6 = j28Var.m();
        byte[] bArr = new byte[m6];
        j28Var.k(0, m6, bArr);
        return new ai8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final jq4 a() {
        return null;
    }

    @Override
    public final void b(ow6 ow6Var) {
        ow6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ai8.class == obj.getClass()) {
                ai8 ai8Var = (ai8) obj;
                if (this.a == ai8Var.a && this.b.equals(ai8Var.b) && this.c.equals(ai8Var.c) && this.d == ai8Var.d && this.e == ai8Var.e && this.f == ai8Var.f && this.g == ai8Var.g && Arrays.equals(this.h, ai8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((et2.j(et2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
