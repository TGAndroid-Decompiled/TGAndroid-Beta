package defpackage;
public final class d90 extends b13 {
    public final long a;
    public final String b;
    public final f90 c;
    public final p90 d;
    public final q90 e;
    public final u90 f;

    public d90(long j, String str, f90 f90Var, p90 p90Var, q90 q90Var, u90 u90Var) {
        this.a = j;
        this.b = str;
        this.c = f90Var;
        this.d = p90Var;
        this.e = q90Var;
        this.f = u90Var;
    }

    public final c90 a() {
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
            if (obj instanceof b13) {
                d90 d90Var = (d90) ((b13) obj);
                if (this.a == d90Var.a && this.b.equals(d90Var.b) && this.c.equals(d90Var.c) && this.d.equals(d90Var.d)) {
                    q90 q90Var = d90Var.e;
                    q90 q90Var2 = this.e;
                    if (q90Var2 == null) {
                        if (q90Var != null) {
                            return false;
                        }
                    } else if (!q90Var2.equals(q90Var)) {
                        return false;
                    }
                    u90 u90Var = d90Var.f;
                    u90 u90Var2 = this.f;
                    if (u90Var2 == null) {
                        if (u90Var == null) {
                            return true;
                        }
                        return false;
                    } else if (u90Var2.equals(u90Var)) {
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
        q90 q90Var = this.e;
        if (q90Var == null) {
            hashCode = 0;
        } else {
            hashCode = q90Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        u90 u90Var = this.f;
        if (u90Var != null) {
            i = u90Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
