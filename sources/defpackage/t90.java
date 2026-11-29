package defpackage;
public final class t90 extends d13 {
    public final long a;
    public final String b;
    public final v90 c;
    public final fa0 d;
    public final ga0 e;
    public final ka0 f;

    public t90(long j, String str, v90 v90Var, fa0 fa0Var, ga0 ga0Var, ka0 ka0Var) {
        this.a = j;
        this.b = str;
        this.c = v90Var;
        this.d = fa0Var;
        this.e = ga0Var;
        this.f = ka0Var;
    }

    public final s90 a() {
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
            if (obj instanceof d13) {
                t90 t90Var = (t90) ((d13) obj);
                if (this.a == t90Var.a && this.b.equals(t90Var.b) && this.c.equals(t90Var.c) && this.d.equals(t90Var.d)) {
                    ga0 ga0Var = t90Var.e;
                    ga0 ga0Var2 = this.e;
                    if (ga0Var2 == null) {
                        if (ga0Var != null) {
                            return false;
                        }
                    } else if (!ga0Var2.equals(ga0Var)) {
                        return false;
                    }
                    ka0 ka0Var = t90Var.f;
                    ka0 ka0Var2 = this.f;
                    if (ka0Var2 == null) {
                        if (ka0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (ka0Var2.equals(ka0Var)) {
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
        ga0 ga0Var = this.e;
        if (ga0Var == null) {
            hashCode = 0;
        } else {
            hashCode = ga0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        ka0 ka0Var = this.f;
        if (ka0Var != null) {
            i = ka0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
