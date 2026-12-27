package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class lu8 implements kt7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public lu8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static lu8 d(te8 te8Var) {
        int m = te8Var.m();
        String n = vt7.n(te8Var.y(te8Var.m(), StandardCharsets.US_ASCII));
        String y = te8Var.y(te8Var.m(), StandardCharsets.UTF_8);
        int m2 = te8Var.m();
        int m3 = te8Var.m();
        int m4 = te8Var.m();
        int m5 = te8Var.m();
        int m6 = te8Var.m();
        byte[] bArr = new byte[m6];
        te8Var.k(0, m6, bArr);
        return new lu8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final void b(r67 r67Var) {
        r67Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lu8.class == obj.getClass()) {
                lu8 lu8Var = (lu8) obj;
                if (this.a == lu8Var.a && this.b.equals(lu8Var.b) && this.c.equals(lu8Var.c) && this.d == lu8Var.d && this.e == lu8Var.e && this.f == lu8Var.f && this.g == lu8Var.g && Arrays.equals(this.h, lu8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((sw2.k(sw2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
