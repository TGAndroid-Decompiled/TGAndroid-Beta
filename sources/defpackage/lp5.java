package defpackage;

import j$.util.Objects;
public final class lp5 implements xj7 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;

    public lp5(int i, String str, String str2, String str3, boolean z, int i2) {
        boolean z2;
        if (i2 != -1 && i2 <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        v2f.f(z2);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i2;
    }

    public static defpackage.lp5 d(java.util.Map r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp5.d(java.util.Map):lp5");
    }

    @Override
    public final cr4 a() {
        return null;
    }

    @Override
    public final void b(hx6 hx6Var) {
        String str = this.c;
        if (str != null) {
            hx6Var.H = str;
        }
        String str2 = this.b;
        if (str2 != null) {
            hx6Var.F = str2;
        }
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lp5.class == obj.getClass()) {
            lp5 lp5Var = (lp5) obj;
            if (this.a == lp5Var.a && Objects.equals(this.b, lp5Var.b) && Objects.equals(this.c, lp5Var.c) && Objects.equals(this.d, lp5Var.d) && this.e == lp5Var.e && this.f == lp5Var.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = (527 + this.a) * 31;
        int i4 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i5 = (i3 + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i4 = str3.hashCode();
        }
        return ((((i6 + i4) * 31) + (this.e ? 1 : 0)) * 31) + this.f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.c + "\", genre=\"" + this.b + "\", bitrate=" + this.a + ", metadataInterval=" + this.f;
    }
}
