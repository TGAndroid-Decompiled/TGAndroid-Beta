package defpackage;
public final class rb0 {
    public final Integer a;
    public final Object b;
    public final ww8 c;
    public final lc0 d;

    public rb0(Integer num, Object obj, ww8 ww8Var, lc0 lc0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = ww8Var;
            this.d = lc0Var;
            return;
        }
        i3g.j("Null payload");
        throw null;
    }

    public static rb0 a(Object obj) {
        return new rb0(null, obj, ww8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rb0) {
                rb0 rb0Var = (rb0) obj;
                Integer num = rb0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(rb0Var.b) && this.c.equals(rb0Var.c)) {
                    lc0 lc0Var = rb0Var.d;
                    lc0 lc0Var2 = this.d;
                    if (lc0Var2 == null) {
                        if (lc0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (lc0Var2.equals(lc0Var)) {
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
        lc0 lc0Var = this.d;
        if (lc0Var != null) {
            i = lc0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
