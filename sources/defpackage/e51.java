package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class e51 extends hx7 implements Serializable {
    public final gt4 a;
    public final hx7 b;

    public e51(gt4 gt4Var, hx7 hx7Var) {
        this.a = gt4Var;
        this.b = hx7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        gt4 gt4Var = this.a;
        return this.b.compare(gt4Var.apply(obj), gt4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e51) {
                e51 e51Var = (e51) obj;
                if (this.a.equals(e51Var.a) && this.b.equals(e51Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
