package defpackage;
public class qw6 {
    public static final qw6 i = new qw6(new pw6());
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

    public qw6(pw6 pw6Var) {
        this.a = gic.i0(pw6Var.a);
        this.c = gic.i0(pw6Var.b);
        this.b = pw6Var.a;
        this.d = pw6Var.b;
        this.e = pw6Var.c;
        this.f = pw6Var.d;
        this.g = pw6Var.e;
        this.h = pw6Var.f;
    }

    public final pw6 a() {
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
        if (!(obj instanceof qw6)) {
            return false;
        }
        qw6 qw6Var = (qw6) obj;
        if (this.b == qw6Var.b && this.d == qw6Var.d && this.e == qw6Var.e && this.f == qw6Var.f && this.g == qw6Var.g && this.h == qw6Var.h) {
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
