package defpackage;
public final class q90 extends u13 {
    public final long a;
    public final String b;
    public final s90 c;
    public final ca0 d;
    public final da0 e;
    public final ha0 f;

    public q90(long j, String str, s90 s90Var, ca0 ca0Var, da0 da0Var, ha0 ha0Var) {
        this.a = j;
        this.b = str;
        this.c = s90Var;
        this.d = ca0Var;
        this.e = da0Var;
        this.f = ha0Var;
    }

    public final p90 a() {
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
            if (obj instanceof u13) {
                q90 q90Var = (q90) ((u13) obj);
                if (this.a == q90Var.a && this.b.equals(q90Var.b) && this.c.equals(q90Var.c) && this.d.equals(q90Var.d)) {
                    da0 da0Var = q90Var.e;
                    da0 da0Var2 = this.e;
                    if (da0Var2 == null) {
                        if (da0Var != null) {
                            return false;
                        }
                    } else if (!da0Var2.equals(da0Var)) {
                        return false;
                    }
                    ha0 ha0Var = q90Var.f;
                    ha0 ha0Var2 = this.f;
                    if (ha0Var2 == null) {
                        if (ha0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (ha0Var2.equals(ha0Var)) {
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
        da0 da0Var = this.e;
        if (da0Var == null) {
            hashCode = 0;
        } else {
            hashCode = da0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        ha0 ha0Var = this.f;
        if (ha0Var != null) {
            i = ha0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
