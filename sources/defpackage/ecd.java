package defpackage;

import java.util.Arrays;
public final class ecd {
    public final go a;
    public final ha4 b;

    public ecd(go goVar, ha4 ha4Var) {
        this.a = goVar;
        this.b = ha4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ecd) {
            ecd ecdVar = (ecd) obj;
            if (r0f.a(this.a, ecdVar.a) && r0f.a(this.b, ecdVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        ap4 ap4Var = new ap4(this);
        ap4Var.a(this.a, "key");
        ap4Var.a(this.b, "feature");
        return ap4Var.toString();
    }
}
