package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class kk8 implements pk7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public kk8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static kk8 d(r48 r48Var) {
        int m = r48Var.m();
        String n = al7.n(r48Var.y(r48Var.m(), StandardCharsets.US_ASCII));
        String y = r48Var.y(r48Var.m(), StandardCharsets.UTF_8);
        int m2 = r48Var.m();
        int m3 = r48Var.m();
        int m4 = r48Var.m();
        int m5 = r48Var.m();
        int m6 = r48Var.m();
        byte[] bArr = new byte[m6];
        r48Var.k(0, m6, bArr);
        return new kk8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final or4 a() {
        return null;
    }

    @Override
    public final void b(zx6 zx6Var) {
        zx6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kk8.class == obj.getClass()) {
                kk8 kk8Var = (kk8) obj;
                if (this.a == kk8Var.a && this.b.equals(kk8Var.b) && this.c.equals(kk8Var.c) && this.d == kk8Var.d && this.e == kk8Var.e && this.f == kk8Var.f && this.g == kk8Var.g && Arrays.equals(this.h, kk8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((gu2.i(gu2.i((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
