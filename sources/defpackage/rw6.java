package defpackage;

import android.os.Bundle;
public final class rw6 {
    public static final rw6 f = new rw6(new qw6());
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        String str = pjf.a;
        g = "0";
        h = "1";
        i = "2";
        j = "3";
        k = "4";
    }

    public rw6(qw6 qw6Var) {
        long j2 = qw6Var.a;
        long j3 = qw6Var.b;
        long j4 = qw6Var.c;
        float f2 = qw6Var.d;
        float f3 = qw6Var.e;
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }

    public final qw6 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        return obj;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        rw6 rw6Var = f;
        long j2 = rw6Var.a;
        long j3 = this.a;
        if (j3 != j2) {
            bundle.putLong(g, j3);
        }
        long j4 = rw6Var.b;
        long j5 = this.b;
        if (j5 != j4) {
            bundle.putLong(h, j5);
        }
        long j6 = rw6Var.c;
        long j7 = this.c;
        if (j7 != j6) {
            bundle.putLong(i, j7);
        }
        float f2 = rw6Var.d;
        float f3 = this.d;
        if (f3 != f2) {
            bundle.putFloat(j, f3);
        }
        float f4 = rw6Var.e;
        float f5 = this.e;
        if (f5 != f4) {
            bundle.putFloat(k, f5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rw6)) {
            return false;
        }
        rw6 rw6Var = (rw6) obj;
        if (this.a == rw6Var.a && this.b == rw6Var.b && this.c == rw6Var.c && this.d == rw6Var.d && this.e == rw6Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        long j2 = this.a;
        long j3 = this.b;
        long j4 = this.c;
        int i3 = ((((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        float f2 = this.d;
        int i4 = 0;
        if (f2 != 0.0f) {
            i2 = Float.floatToIntBits(f2);
        } else {
            i2 = 0;
        }
        int i5 = (i3 + i2) * 31;
        float f3 = this.e;
        if (f3 != 0.0f) {
            i4 = Float.floatToIntBits(f3);
        }
        return i5 + i4;
    }
}
