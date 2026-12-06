package defpackage;
public class ix6 {
    public static final ix6 i = new ix6(new hx6());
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

    public ix6(hx6 hx6Var) {
        this.a = dkc.i0(hx6Var.a);
        this.c = dkc.i0(hx6Var.b);
        this.b = hx6Var.a;
        this.d = hx6Var.b;
        this.e = hx6Var.c;
        this.f = hx6Var.d;
        this.g = hx6Var.e;
        this.h = hx6Var.f;
    }

    public final hx6 a() {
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
        if (!(obj instanceof ix6)) {
            return false;
        }
        ix6 ix6Var = (ix6) obj;
        if (this.b == ix6Var.b && this.d == ix6Var.d && this.e == ix6Var.e && this.f == ix6Var.f && this.g == ix6Var.g && this.h == ix6Var.h) {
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
