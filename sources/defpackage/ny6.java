package defpackage;
public class ny6 {
    public static final ny6 i = new ny6(new my6());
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

    public ny6(my6 my6Var) {
        this.a = wkc.i0(my6Var.a);
        this.c = wkc.i0(my6Var.b);
        this.b = my6Var.a;
        this.d = my6Var.b;
        this.e = my6Var.c;
        this.f = my6Var.d;
        this.g = my6Var.e;
        this.h = my6Var.f;
    }

    public final my6 a() {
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
        if (!(obj instanceof ny6)) {
            return false;
        }
        ny6 ny6Var = (ny6) obj;
        if (this.b == ny6Var.b && this.d == ny6Var.d && this.e == ny6Var.e && this.f == ny6Var.f && this.g == ny6Var.g && this.h == ny6Var.h) {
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
