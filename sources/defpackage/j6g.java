package defpackage;

import java.util.Arrays;
public final class j6g implements jp {
    public static final j6g c;
    public final boolean a;
    public final String b;

    static {
        cj9 cj9Var = new cj9((byte) 21);
        cj9Var.b = Boolean.FALSE;
        c = new j6g(cj9Var);
    }

    public j6g(cj9 cj9Var) {
        this.a = ((Boolean) cj9Var.b).booleanValue();
        this.b = (String) cj9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j6g)) {
            return false;
        }
        j6g j6gVar = (j6g) obj;
        if (tth.a(null, null) && this.a == j6gVar.a && tth.a(this.b, j6gVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
