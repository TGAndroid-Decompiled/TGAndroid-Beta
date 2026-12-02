package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class ui8 implements yj7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public ui8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static ui8 d(d38 d38Var) {
        int m = d38Var.m();
        String n = jk7.n(d38Var.y(d38Var.m(), StandardCharsets.US_ASCII));
        String y = d38Var.y(d38Var.m(), StandardCharsets.UTF_8);
        int m2 = d38Var.m();
        int m3 = d38Var.m();
        int m4 = d38Var.m();
        int m5 = d38Var.m();
        int m6 = d38Var.m();
        byte[] bArr = new byte[m6];
        d38Var.k(0, m6, bArr);
        return new ui8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final dr4 a() {
        return null;
    }

    @Override
    public final void b(ix6 ix6Var) {
        ix6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ui8.class == obj.getClass()) {
                ui8 ui8Var = (ui8) obj;
                if (this.a == ui8Var.a && this.b.equals(ui8Var.b) && this.c.equals(ui8Var.c) && this.d == ui8Var.d && this.e == ui8Var.e && this.f == ui8Var.f && this.g == ui8Var.g && Arrays.equals(this.h, ui8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((wt2.j(wt2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
