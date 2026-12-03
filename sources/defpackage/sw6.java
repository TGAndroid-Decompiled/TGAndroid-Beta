package defpackage;
public class sw6 {
    public static final sw6 i = new sw6(new rw6());
    public static final String j = "0";
    public static final String k = "1";
    public static final String l = "2";
    public static final String m = "3";
    public static final String n = "4";
    public static final String o = "5";
    public static final String p = "6";
    public static final String q = "7";
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public sw6(rw6 rw6Var) {
        this.a = hic.i0(rw6Var.a);
        this.c = hic.i0(rw6Var.b);
        this.b = rw6Var.a;
        this.d = rw6Var.b;
        this.e = rw6Var.c;
        this.f = rw6Var.d;
        this.g = rw6Var.e;
        this.h = rw6Var.f;
    }

    public final rw6 a() {
        ?? obj = new Object();
        obj.a = this.b;
        obj.b = this.d;
        obj.c = this.e;
        obj.d = this.f;
        obj.e = this.g;
        obj.f = this.h;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw6)) {
            return false;
        }
        sw6 sw6Var = (sw6) obj;
        if (this.b == sw6Var.b && this.d == sw6Var.d && this.e == sw6Var.e && this.f == sw6Var.f && this.g == sw6Var.g && this.h == sw6Var.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.b;
        long j3 = this.d;
        return (((((((((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
