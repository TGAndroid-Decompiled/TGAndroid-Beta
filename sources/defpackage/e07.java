package defpackage;
public class e07 {
    public static final e07 i = new e07(new d07());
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

    public e07(d07 d07Var) {
        this.a = spc.i0(d07Var.a);
        this.c = spc.i0(d07Var.b);
        this.b = d07Var.a;
        this.d = d07Var.b;
        this.e = d07Var.c;
        this.f = d07Var.d;
        this.g = d07Var.e;
        this.h = d07Var.f;
    }

    public final d07 a() {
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
        if (!(obj instanceof e07)) {
            return false;
        }
        e07 e07Var = (e07) obj;
        if (this.b == e07Var.b && this.d == e07Var.d && this.e == e07Var.e && this.f == e07Var.f && this.g == e07Var.g && this.h == e07Var.h) {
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
