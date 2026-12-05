package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ck8 implements jk7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ck8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ck8 d(l48 l48Var) {
        int m = l48Var.m();
        String n = uk7.n(l48Var.y(l48Var.m(), StandardCharsets.US_ASCII));
        String y = l48Var.y(l48Var.m(), StandardCharsets.UTF_8);
        int m2 = l48Var.m();
        int m3 = l48Var.m();
        int m4 = l48Var.m();
        int m5 = l48Var.m();
        int m6 = l48Var.m();
        byte[] bArr = new byte[m6];
        l48Var.k(0, m6, bArr);
        return new ck8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final mr4 a() {
        return null;
    }

    @Override
    public final void b(tx6 tx6Var) {
        tx6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ck8.class == obj.getClass()) {
                ck8 ck8Var = (ck8) obj;
                if (this.a == ck8Var.a && this.b.equals(ck8Var.b) && this.c.equals(ck8Var.c) && this.d == ck8Var.d && this.e == ck8Var.e && this.f == ck8Var.f && this.g == ck8Var.g && Arrays.equals(this.h, ck8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((zt2.j(zt2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
