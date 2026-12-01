package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class di8 implements ej7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public di8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static di8 d(m28 m28Var) {
        int m = m28Var.m();
        String n = pj7.n(m28Var.y(m28Var.m(), StandardCharsets.US_ASCII));
        String y = m28Var.y(m28Var.m(), StandardCharsets.UTF_8);
        int m2 = m28Var.m();
        int m3 = m28Var.m();
        int m4 = m28Var.m();
        int m5 = m28Var.m();
        int m6 = m28Var.m();
        byte[] bArr = new byte[m6];
        m28Var.k(0, m6, bArr);
        return new di8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final kq4 a() {
        return null;
    }

    @Override
    public final void b(pw6 pw6Var) {
        pw6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && di8.class == obj.getClass()) {
                di8 di8Var = (di8) obj;
                if (this.a == di8Var.a && this.b.equals(di8Var.b) && this.c.equals(di8Var.c) && this.d == di8Var.d && this.e == di8Var.e && this.f == di8Var.f && this.g == di8Var.g && Arrays.equals(this.h, di8Var.h)) {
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
