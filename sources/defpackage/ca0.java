package defpackage;
public final class ca0 extends o23 {
    public final long a;
    public final String b;
    public final ea0 c;
    public final oa0 d;
    public final pa0 e;
    public final ta0 f;

    public ca0(long j, String str, ea0 ea0Var, oa0 oa0Var, pa0 pa0Var, ta0 ta0Var) {
        this.a = j;
        this.b = str;
        this.c = ea0Var;
        this.d = oa0Var;
        this.e = pa0Var;
        this.f = ta0Var;
    }

    public final ba0 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof o23) {
                ca0 ca0Var = (ca0) ((o23) obj);
                if (this.a == ca0Var.a && this.b.equals(ca0Var.b) && this.c.equals(ca0Var.c) && this.d.equals(ca0Var.d)) {
                    pa0 pa0Var = ca0Var.e;
                    pa0 pa0Var2 = this.e;
                    if (pa0Var2 == null) {
                        if (pa0Var != null) {
                            return false;
                        }
                    } else if (!pa0Var2.equals(pa0Var)) {
                        return false;
                    }
                    ta0 ta0Var = ca0Var.f;
                    ta0 ta0Var2 = this.f;
                    if (ta0Var2 == null) {
                        if (ta0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (ta0Var2.equals(ta0Var)) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        long j = this.a;
        int hashCode2 = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        int i = 0;
        pa0 pa0Var = this.e;
        if (pa0Var == null) {
            hashCode = 0;
        } else {
            hashCode = pa0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        ta0 ta0Var = this.f;
        if (ta0Var != null) {
            i = ta0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
