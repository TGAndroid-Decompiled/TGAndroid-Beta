package defpackage;
public final class jb0 {
    public final Integer a;
    public final Object b;
    public final i29 c;
    public final dc0 d;

    public jb0(Integer num, Object obj, i29 i29Var, dc0 dc0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = i29Var;
            this.d = dc0Var;
            return;
        }
        ild.c("Null payload");
        throw null;
    }

    public static jb0 a(Object obj) {
        return new jb0(null, obj, i29.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jb0) {
                jb0 jb0Var = (jb0) obj;
                Integer num = jb0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(jb0Var.b) && this.c.equals(jb0Var.c)) {
                    dc0 dc0Var = jb0Var.d;
                    dc0 dc0Var2 = this.d;
                    if (dc0Var2 == null) {
                        if (dc0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (dc0Var2.equals(dc0Var)) {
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
        dc0 dc0Var = this.d;
        if (dc0Var != null) {
            i = dc0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
