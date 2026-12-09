package defpackage;

import java.util.Arrays;
public final class rfd {
    public final gp a;
    public final ib4 b;

    public rfd(gp gpVar, ib4 ib4Var) {
        this.a = gpVar;
        this.b = ib4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rfd) {
            rfd rfdVar = (rfd) obj;
            if (m4f.a(this.a, rfdVar.a) && m4f.a(this.b, rfdVar.b)) {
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
        kt4 kt4Var = new kt4(this);
        kt4Var.d(this.a, "key");
        kt4Var.d(this.b, "feature");
        return kt4Var.toString();
    }
}
