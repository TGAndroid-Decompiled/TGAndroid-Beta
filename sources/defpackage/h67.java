package defpackage;
public class h67 {
    public static final h67 i = new h67(new g67());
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

    public h67(g67 g67Var) {
        this.a = ayc.n0(g67Var.a);
        this.c = ayc.n0(g67Var.b);
        this.b = g67Var.a;
        this.d = g67Var.b;
        this.e = g67Var.c;
        this.f = g67Var.d;
        this.g = g67Var.e;
        this.h = g67Var.f;
    }

    public final g67 a() {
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
        if (!(obj instanceof h67)) {
            return false;
        }
        h67 h67Var = (h67) obj;
        if (this.b == h67Var.b && this.d == h67Var.d && this.e == h67Var.e && this.f == h67Var.f && this.g == h67Var.g && this.h == h67Var.h) {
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
