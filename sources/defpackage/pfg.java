package defpackage;

import java.util.Arrays;
public final class pfg {
    public final vp a;
    public final sa4 b;

    public pfg(vp vpVar, sa4 sa4Var) {
        this.a = vpVar;
        this.b = sa4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pfg) {
            pfg pfgVar = (pfg) obj;
            if (t5i.a(this.a, pfgVar.a) && t5i.a(this.b, pfgVar.b)) {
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
        nw3 nw3Var = new nw3(this);
        nw3Var.j(this.a, "key");
        nw3Var.j(this.b, "feature");
        return nw3Var.toString();
    }
}
