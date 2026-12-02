package defpackage;

import java.util.Arrays;
public final class edd {
    public final to a;
    public final bb4 b;

    public edd(to toVar, bb4 bb4Var) {
        this.a = toVar;
        this.b = bb4Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof edd) {
            edd eddVar = (edd) obj;
            if (q1f.a(this.a, eddVar.a) && q1f.a(this.b, eddVar.b)) {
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
        tp4 tp4Var = new tp4(this);
        tp4Var.a(this.a, "key");
        tp4Var.a(this.b, "feature");
        return tp4Var.toString();
    }
}
