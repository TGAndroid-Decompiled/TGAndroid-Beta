package defpackage;
public class s57 {
    public static final s57 i = new s57(new r57());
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

    public s57(r57 r57Var) {
        this.a = swc.n0(r57Var.a);
        this.c = swc.n0(r57Var.b);
        this.b = r57Var.a;
        this.d = r57Var.b;
        this.e = r57Var.c;
        this.f = r57Var.d;
        this.g = r57Var.e;
        this.h = r57Var.f;
    }

    public final r57 a() {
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
        if (!(obj instanceof s57)) {
            return false;
        }
        s57 s57Var = (s57) obj;
        if (this.b == s57Var.b && this.d == s57Var.d && this.e == s57Var.e && this.f == s57Var.f && this.g == s57Var.g && this.h == s57Var.h) {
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
