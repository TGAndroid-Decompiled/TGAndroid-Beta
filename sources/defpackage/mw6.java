package defpackage;
public class mw6 {
    public static final mw6 i = new mw6(new lw6());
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

    public mw6(lw6 lw6Var) {
        this.a = pjf.n0(lw6Var.a);
        this.c = pjf.n0(lw6Var.b);
        this.b = lw6Var.a;
        this.d = lw6Var.b;
        this.e = lw6Var.c;
        this.f = lw6Var.d;
        this.g = lw6Var.e;
        this.h = lw6Var.f;
    }

    public final lw6 a() {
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
        if (!(obj instanceof mw6)) {
            return false;
        }
        mw6 mw6Var = (mw6) obj;
        if (this.b == mw6Var.b && this.d == mw6Var.d && this.e == mw6Var.e && this.f == mw6Var.f && this.g == mw6Var.g && this.h == mw6Var.h) {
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
