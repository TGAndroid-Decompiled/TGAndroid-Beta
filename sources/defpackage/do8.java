package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class do8 implements nn7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public do8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static do8 d(m88 m88Var) {
        int m = m88Var.m();
        String n = yn7.n(m88Var.y(m88Var.m(), StandardCharsets.US_ASCII));
        String y = m88Var.y(m88Var.m(), StandardCharsets.UTF_8);
        int m2 = m88Var.m();
        int m3 = m88Var.m();
        int m4 = m88Var.m();
        int m5 = m88Var.m();
        int m6 = m88Var.m();
        byte[] bArr = new byte[m6];
        m88Var.k(0, m6, bArr);
        return new do8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final void b(v07 v07Var) {
        v07Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && do8.class == obj.getClass()) {
                do8 do8Var = (do8) obj;
                if (this.a == do8Var.a && this.b.equals(do8Var.b) && this.c.equals(do8Var.c) && this.d == do8Var.d && this.e == do8Var.e && this.f == do8Var.f && this.g == do8Var.g && Arrays.equals(this.h, do8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((xu2.h(xu2.h((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
