package defpackage;
public final class na0 extends t33 {
    public final long a;
    public final String b;
    public final pa0 c;
    public final za0 d;
    public final ab0 e;
    public final eb0 f;

    public na0(long j, String str, pa0 pa0Var, za0 za0Var, ab0 ab0Var, eb0 eb0Var) {
        this.a = j;
        this.b = str;
        this.c = pa0Var;
        this.d = za0Var;
        this.e = ab0Var;
        this.f = eb0Var;
    }

    public final ma0 a() {
        ?? obj = new Object();
        obj.b = this.a;
        obj.c = this.b;
        obj.d = this.c;
        obj.e = this.d;
        obj.f = this.e;
        obj.g = this.f;
        obj.a = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof t33) {
                na0 na0Var = (na0) ((t33) obj);
                if (this.a == na0Var.a && this.b.equals(na0Var.b) && this.c.equals(na0Var.c) && this.d.equals(na0Var.d)) {
                    ab0 ab0Var = na0Var.e;
                    ab0 ab0Var2 = this.e;
                    if (ab0Var2 == null) {
                        if (ab0Var != null) {
                            return false;
                        }
                    } else if (!ab0Var2.equals(ab0Var)) {
                        return false;
                    }
                    eb0 eb0Var = na0Var.f;
                    eb0 eb0Var2 = this.f;
                    if (eb0Var2 == null) {
                        if (eb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (eb0Var2.equals(eb0Var)) {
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
        ab0 ab0Var = this.e;
        if (ab0Var == null) {
            hashCode = 0;
        } else {
            hashCode = ab0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        eb0 eb0Var = this.f;
        if (eb0Var != null) {
            i = eb0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
