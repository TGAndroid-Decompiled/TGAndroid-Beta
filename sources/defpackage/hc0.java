package defpackage;
public final class hc0 {
    public final Integer a;
    public final Object b;
    public final q39 c;
    public final bd0 d;

    public hc0(Integer num, Object obj, q39 q39Var, bd0 bd0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = q39Var;
            this.d = bd0Var;
            return;
        }
        yaf.i("Null payload");
        throw null;
    }

    public static hc0 a(Object obj) {
        return new hc0(null, obj, q39.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof hc0) {
                hc0 hc0Var = (hc0) obj;
                Integer num = hc0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(hc0Var.b) && this.c.equals(hc0Var.c)) {
                    bd0 bd0Var = hc0Var.d;
                    bd0 bd0Var2 = this.d;
                    if (bd0Var2 == null) {
                        if (bd0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (bd0Var2.equals(bd0Var)) {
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
        int i = 0;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode2 = (((((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        bd0 bd0Var = this.d;
        if (bd0Var != null) {
            i = bd0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
