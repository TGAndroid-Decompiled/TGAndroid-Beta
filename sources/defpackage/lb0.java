package defpackage;
public final class lb0 extends o43 {
    public final long a;
    public final String b;
    public final nb0 c;
    public final xb0 d;
    public final yb0 e;
    public final cc0 f;

    public lb0(long j, String str, nb0 nb0Var, xb0 xb0Var, yb0 yb0Var, cc0 cc0Var) {
        this.a = j;
        this.b = str;
        this.c = nb0Var;
        this.d = xb0Var;
        this.e = yb0Var;
        this.f = cc0Var;
    }

    public final kb0 a() {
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
            if (obj instanceof o43) {
                lb0 lb0Var = (lb0) ((o43) obj);
                if (this.a == lb0Var.a && this.b.equals(lb0Var.b) && this.c.equals(lb0Var.c) && this.d.equals(lb0Var.d)) {
                    yb0 yb0Var = lb0Var.e;
                    yb0 yb0Var2 = this.e;
                    if (yb0Var2 == null) {
                        if (yb0Var != null) {
                            return false;
                        }
                    } else if (!yb0Var2.equals(yb0Var)) {
                        return false;
                    }
                    cc0 cc0Var = lb0Var.f;
                    cc0 cc0Var2 = this.f;
                    if (cc0Var2 == null) {
                        if (cc0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (cc0Var2.equals(cc0Var)) {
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
        yb0 yb0Var = this.e;
        if (yb0Var == null) {
            hashCode = 0;
        } else {
            hashCode = yb0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        cc0 cc0Var = this.f;
        if (cc0Var != null) {
            i = cc0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
