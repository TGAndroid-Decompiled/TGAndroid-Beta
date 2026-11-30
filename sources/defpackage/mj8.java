package defpackage;

import android.os.Bundle;
import j$.util.Objects;
public final class mj8 {
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Object a;
    public final int b;
    public final lv6 c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;

    static {
        String str = egc.a;
        j = "0";
        k = "1";
        l = "2";
        m = "3";
        n = "4";
        o = "5";
        p = "6";
    }

    public mj8(Object obj, int i, lv6 lv6Var, Object obj2, int i2, long j2, long j3, int i3, int i4) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        u0f.f(i2 >= 0);
        this.a = obj;
        this.b = i;
        this.c = lv6Var;
        this.d = obj2;
        this.e = i2;
        this.f = j2;
        this.g = j3;
        this.h = i3;
        this.i = i4;
    }

    public final boolean a(mj8 mj8Var) {
        if (this.b == mj8Var.b && this.e == mj8Var.e && this.f == mj8Var.f && this.g == mj8Var.g && this.h == mj8Var.h && this.i == mj8Var.i && Objects.equals(this.c, mj8Var.c)) {
            return true;
        }
        return false;
    }

    public final mj8 b(boolean z, boolean z2) {
        int i;
        lv6 lv6Var;
        long j2;
        long j3;
        int i2;
        int i3;
        if (z && z2) {
            return this;
        }
        int i4 = 0;
        if (z2) {
            i = this.b;
        } else {
            i = 0;
        }
        if (z) {
            lv6Var = this.c;
        } else {
            lv6Var = null;
        }
        if (z2) {
            i4 = this.e;
        }
        int i5 = i4;
        if (z) {
            long j4 = this.f;
            long j5 = this.g;
            i2 = this.h;
            i3 = this.i;
            j3 = j5;
            j2 = j4;
        } else {
            j2 = 0;
            j3 = 0;
            i2 = -1;
            i3 = -1;
        }
        return new mj8(this.a, i, lv6Var, this.d, i5, j2, j3, i2, i3);
    }

    public final Bundle c(int i) {
        Bundle bundle = new Bundle();
        int i2 = this.b;
        if (i < 3 || i2 != 0) {
            bundle.putInt(j, i2);
        }
        lv6 lv6Var = this.c;
        if (lv6Var != null) {
            bundle.putBundle(k, lv6Var.b(i, false));
        }
        int i3 = this.e;
        if (i < 3 || i3 != 0) {
            bundle.putInt(l, i3);
        }
        long j2 = this.f;
        if (i < 3 || j2 != 0) {
            bundle.putLong(m, j2);
        }
        long j3 = this.g;
        if (i < 3 || j3 != 0) {
            bundle.putLong(n, j3);
        }
        int i4 = this.h;
        if (i4 != -1) {
            bundle.putInt(o, i4);
        }
        int i5 = this.i;
        if (i5 != -1) {
            bundle.putInt(p, i5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mj8.class == obj.getClass()) {
            mj8 mj8Var = (mj8) obj;
            if (a(mj8Var) && Objects.equals(this.a, mj8Var.a) && Objects.equals(this.d, mj8Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.b + ", period=" + this.e + ", pos=" + this.f;
        int i = this.h;
        if (i == -1) {
            return str;
        }
        StringBuilder l2 = b00.l(str, ", contentPos=");
        l2.append(this.g);
        l2.append(", adGroup=");
        l2.append(i);
        l2.append(", ad=");
        l2.append(this.i);
        return l2.toString();
    }
}
