package defpackage;
public final class mb0 {
    public final Integer a;
    public final Object b;
    public final xr8 c;
    public final gc0 d;

    public mb0(Integer num, Object obj, xr8 xr8Var, gc0 gc0Var) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            this.c = xr8Var;
            this.d = gc0Var;
            return;
        }
        scg.i("Null payload");
        throw null;
    }

    public static mb0 a(Object obj) {
        return new mb0(null, obj, xr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mb0) {
                mb0 mb0Var = (mb0) obj;
                Integer num = mb0Var.a;
                Integer num2 = this.a;
                if (num2 == null) {
                    if (num != null) {
                        return false;
                    }
                } else if (!num2.equals(num)) {
                    return false;
                }
                if (this.b.equals(mb0Var.b) && this.c.equals(mb0Var.c)) {
                    gc0 gc0Var = mb0Var.d;
                    gc0 gc0Var2 = this.d;
                    if (gc0Var2 == null) {
                        if (gc0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (gc0Var2.equals(gc0Var)) {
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
        gc0 gc0Var = this.d;
        if (gc0Var != null) {
            i = gc0Var.hashCode();
        }
        return (hashCode2 ^ i) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
