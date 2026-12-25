package defpackage;
public final class jc0 {
    public final Integer a;
    public final Object b;
    public final v29 c;
    public final dd0 d;

    public jc0(Integer num, Object obj, v29 v29Var, dd0 dd0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = v29Var;
            this.d = dd0Var;
            return;
        }
        pod.j("Null payload");
        throw null;
    }

    public static jc0 a(Object obj) {
        return new jc0(null, obj, v29.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jc0) {
                jc0 jc0Var = (jc0) obj;
                Integer num = jc0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(jc0Var.b) && this.c.equals(jc0Var.c)) {
                    dd0 dd0Var = jc0Var.d;
                    dd0 dd0Var2 = this.d;
                    if (dd0Var2 == null) {
                        if (dd0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (dd0Var2.equals(dd0Var)) {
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
        dd0 dd0Var = this.d;
        if (dd0Var != null) {
            i = dd0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
