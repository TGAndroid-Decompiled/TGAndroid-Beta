package defpackage;
public class j07 {
    public static final j07 i = new j07(new i07());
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

    public j07(i07 i07Var) {
        this.a = lbf.n0(i07Var.a);
        this.c = lbf.n0(i07Var.b);
        this.b = i07Var.a;
        this.d = i07Var.b;
        this.e = i07Var.c;
        this.f = i07Var.d;
        this.g = i07Var.e;
        this.h = i07Var.f;
    }

    public final i07 a() {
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
        if (!(obj instanceof j07)) {
            return false;
        }
        j07 j07Var = (j07) obj;
        if (this.b == j07Var.b && this.d == j07Var.d && this.e == j07Var.e && this.f == j07Var.f && this.g == j07Var.g && this.h == j07Var.h) {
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
