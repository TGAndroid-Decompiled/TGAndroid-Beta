package defpackage;

import java.util.Arrays;
public final class fcd {
    public final go a;
    public final ga4 b;

    public fcd(go goVar, ga4 ga4Var) {
        this.a = goVar;
        this.b = ga4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fcd) {
            fcd fcdVar = (fcd) obj;
            if (s0f.a(this.a, fcdVar.a) && s0f.a(this.b, fcdVar.b)) {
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
        zo4 zo4Var = new zo4(this);
        zo4Var.a(this.a, "key");
        zo4Var.a(this.b, "feature");
        return zo4Var.toString();
    }
}
