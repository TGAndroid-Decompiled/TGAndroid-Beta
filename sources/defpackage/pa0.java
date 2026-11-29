package defpackage;
public final class pa0 {
    public final Integer a;
    public final Object b;
    public final dp8 c;
    public final jb0 d;

    public pa0(Integer num, Object obj, dp8 dp8Var, jb0 jb0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = dp8Var;
            this.d = jb0Var;
            return;
        }
        w3d.j("Null payload");
        throw null;
    }

    public static pa0 a(Object obj) {
        return new pa0(null, obj, dp8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof pa0) {
                pa0 pa0Var = (pa0) obj;
                Integer num = pa0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(pa0Var.b) && this.c.equals(pa0Var.c)) {
                    jb0 jb0Var = pa0Var.d;
                    jb0 jb0Var2 = this.d;
                    if (jb0Var2 == null) {
                        if (jb0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (jb0Var2.equals(jb0Var)) {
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
        jb0 jb0Var = this.d;
        if (jb0Var != null) {
            i = jb0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
