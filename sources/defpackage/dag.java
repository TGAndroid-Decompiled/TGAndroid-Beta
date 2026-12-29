package defpackage;

import java.util.Arrays;
public final class dag implements jp {
    public static final dag c;
    public final boolean a;
    public final String b;

    static {
        uk9 uk9Var = new uk9((byte) 21, false);
        uk9Var.b = Boolean.FALSE;
        c = new dag(uk9Var);
    }

    public dag(uk9 uk9Var) {
        this.a = ((Boolean) uk9Var.b).booleanValue();
        this.b = (String) uk9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dag)) {
            return false;
        }
        dag dagVar = (dag) obj;
        if (kxh.a(null, null) && this.a == dagVar.a && kxh.a(this.b, dagVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
