package defpackage;
public final class sa0 {
    public final Integer a;
    public final Object b;
    public final mt8 c;
    public final mb0 d;

    public sa0(Integer num, Object obj, mt8 mt8Var, mb0 mb0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = mt8Var;
            this.d = mb0Var;
            return;
        }
        i8d.i("Null payload");
        throw null;
    }

    public static sa0 a(Object obj) {
        return new sa0(null, obj, mt8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof sa0) {
                sa0 sa0Var = (sa0) obj;
                Integer num = sa0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(sa0Var.b) && this.c.equals(sa0Var.c)) {
                    mb0 mb0Var = sa0Var.d;
                    mb0 mb0Var2 = this.d;
                    if (mb0Var2 == null) {
                        if (mb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (mb0Var2.equals(mb0Var)) {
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
        mb0 mb0Var = this.d;
        if (mb0Var != null) {
            i = mb0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
