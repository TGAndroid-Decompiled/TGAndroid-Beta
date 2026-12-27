package defpackage;
public class a67 {
    public static final a67 i = new a67(new z57());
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

    public a67(z57 z57Var) {
        this.a = ghe.n0(z57Var.a);
        this.c = ghe.n0(z57Var.b);
        this.b = z57Var.a;
        this.d = z57Var.b;
        this.e = z57Var.c;
        this.f = z57Var.d;
        this.g = z57Var.e;
        this.h = z57Var.f;
    }

    public final z57 a() {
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
        if (!(obj instanceof a67)) {
            return false;
        }
        a67 a67Var = (a67) obj;
        if (this.b == a67Var.b && this.d == a67Var.d && this.e == a67Var.e && this.f == a67Var.f && this.g == a67Var.g && this.h == a67Var.h) {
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
