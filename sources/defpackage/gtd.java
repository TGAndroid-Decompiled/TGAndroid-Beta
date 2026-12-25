package defpackage;

import java.util.Arrays;
public final class gtd {
    public final iq a;
    public final ng4 b;

    public gtd(iq iqVar, ng4 ng4Var) {
        this.a = iqVar;
        this.b = ng4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gtd) {
            gtd gtdVar = (gtd) obj;
            if (lif.a(this.a, gtdVar.a) && lif.a(this.b, gtdVar.b)) {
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
        at4 at4Var = new at4(this);
        at4Var.b(this.a, "key");
        at4Var.b(this.b, "feature");
        return at4Var.toString();
    }
}
