package defpackage;
public final class ma0 {
    public final Integer a;
    public final Object b;
    public final wr8 c;
    public final gb0 d;

    public ma0(Integer num, Object obj, wr8 wr8Var, gb0 gb0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = wr8Var;
            this.d = gb0Var;
            return;
        }
        h7d.j("Null payload");
        throw null;
    }

    public static ma0 a(Object obj) {
        return new ma0(null, obj, wr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ma0) {
                ma0 ma0Var = (ma0) obj;
                Integer num = ma0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(ma0Var.b) && this.c.equals(ma0Var.c)) {
                    gb0 gb0Var = ma0Var.d;
                    gb0 gb0Var2 = this.d;
                    if (gb0Var2 == null) {
                        if (gb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (gb0Var2.equals(gb0Var)) {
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
        gb0 gb0Var = this.d;
        if (gb0Var != null) {
            i = gb0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
