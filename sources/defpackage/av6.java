package defpackage;
public class av6 {
    public static final av6 i = new av6(new zu6());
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

    public av6(zu6 zu6Var) {
        this.a = egc.i0(zu6Var.a);
        this.c = egc.i0(zu6Var.b);
        this.b = zu6Var.a;
        this.d = zu6Var.b;
        this.e = zu6Var.c;
        this.f = zu6Var.d;
        this.g = zu6Var.e;
        this.h = zu6Var.f;
    }

    public final zu6 a() {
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
        if (!(obj instanceof av6)) {
            return false;
        }
        av6 av6Var = (av6) obj;
        if (this.b == av6Var.b && this.d == av6Var.d && this.e == av6Var.e && this.f == av6Var.f && this.g == av6Var.g && this.h == av6Var.h) {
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
