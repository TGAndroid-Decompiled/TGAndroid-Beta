package defpackage;
public class su6 {
    public static final su6 i = new su6(new ru6());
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

    public su6(ru6 ru6Var) {
        this.a = ifc.i0(ru6Var.a);
        this.c = ifc.i0(ru6Var.b);
        this.b = ru6Var.a;
        this.d = ru6Var.b;
        this.e = ru6Var.c;
        this.f = ru6Var.d;
        this.g = ru6Var.e;
        this.h = ru6Var.f;
    }

    public final ru6 a() {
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
        if (!(obj instanceof su6)) {
            return false;
        }
        su6 su6Var = (su6) obj;
        if (this.b == su6Var.b && this.d == su6Var.d && this.e == su6Var.e && this.f == su6Var.f && this.g == su6Var.g && this.h == su6Var.h) {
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
