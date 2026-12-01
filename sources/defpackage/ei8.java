package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ei8 implements ej7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ei8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ei8 d(n28 n28Var) {
        int m = n28Var.m();
        String n = pj7.n(n28Var.y(n28Var.m(), StandardCharsets.US_ASCII));
        String y = n28Var.y(n28Var.m(), StandardCharsets.UTF_8);
        int m2 = n28Var.m();
        int m3 = n28Var.m();
        int m4 = n28Var.m();
        int m5 = n28Var.m();
        int m6 = n28Var.m();
        byte[] bArr = new byte[m6];
        n28Var.k(0, m6, bArr);
        return new ei8(m, n, y, m2, m3, m4, m5, bArr);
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
            if (obj != null && ei8.class == obj.getClass()) {
                ei8 ei8Var = (ei8) obj;
                if (this.a == ei8Var.a && this.b.equals(ei8Var.b) && this.c.equals(ei8Var.c) && this.d == ei8Var.d && this.e == ei8Var.e && this.f == ei8Var.f && this.g == ei8Var.g && Arrays.equals(this.h, ei8Var.h)) {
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
