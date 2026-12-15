package defpackage;
public class cz6 {
    public static final cz6 i = new cz6(new bz6());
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

    public cz6(bz6 bz6Var) {
        this.a = smc.i0(bz6Var.a);
        this.c = smc.i0(bz6Var.b);
        this.b = bz6Var.a;
        this.d = bz6Var.b;
        this.e = bz6Var.c;
        this.f = bz6Var.d;
        this.g = bz6Var.e;
        this.h = bz6Var.f;
    }

    public final bz6 a() {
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
        if (!(obj instanceof cz6)) {
            return false;
        }
        cz6 cz6Var = (cz6) obj;
        if (this.b == cz6Var.b && this.d == cz6Var.d && this.e == cz6Var.e && this.f == cz6Var.f && this.g == cz6Var.g && this.h == cz6Var.h) {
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
