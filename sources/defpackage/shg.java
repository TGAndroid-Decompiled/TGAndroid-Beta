package defpackage;

import java.util.Arrays;
public final class shg implements lp {
    public static final shg c;
    public final boolean a;
    public final String b;

    static {
        k49 k49Var = new k49((byte) 26);
        k49Var.c = Boolean.FALSE;
        c = new shg(k49Var);
    }

    public shg(k49 k49Var) {
        this.a = ((Boolean) k49Var.c).booleanValue();
        this.b = (String) k49Var.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof shg)) {
            return false;
        }
        shg shgVar = (shg) obj;
        if (t5i.a(null, null) && this.a == shgVar.a && t5i.a(this.b, shgVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
