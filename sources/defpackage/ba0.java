package defpackage;
public final class ba0 extends e23 {
    public final long a;
    public final String b;
    public final da0 c;
    public final na0 d;
    public final oa0 e;
    public final sa0 f;

    public ba0(long j, String str, da0 da0Var, na0 na0Var, oa0 oa0Var, sa0 sa0Var) {
        this.a = j;
        this.b = str;
        this.c = da0Var;
        this.d = na0Var;
        this.e = oa0Var;
        this.f = sa0Var;
    }

    public final aa0 a() {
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
            if (obj instanceof e23) {
                ba0 ba0Var = (ba0) ((e23) obj);
                if (this.a == ba0Var.a && this.b.equals(ba0Var.b) && this.c.equals(ba0Var.c) && this.d.equals(ba0Var.d)) {
                    oa0 oa0Var = ba0Var.e;
                    oa0 oa0Var2 = this.e;
                    if (oa0Var2 == null) {
                        if (oa0Var != null) {
                            return false;
                        }
                    } else if (!oa0Var2.equals(oa0Var)) {
                        return false;
                    }
                    sa0 sa0Var = ba0Var.f;
                    sa0 sa0Var2 = this.f;
                    if (sa0Var2 == null) {
                        if (sa0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (sa0Var2.equals(sa0Var)) {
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
        oa0 oa0Var = this.e;
        if (oa0Var == null) {
            hashCode = 0;
        } else {
            hashCode = oa0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        sa0 sa0Var = this.f;
        if (sa0Var != null) {
            i = sa0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
