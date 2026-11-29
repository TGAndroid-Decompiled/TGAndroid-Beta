package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class d61 extends jw7 implements Serializable {
    public final gt4 a;
    public final jw7 b;

    public d61(gt4 gt4Var, jw7 jw7Var) {
        this.a = gt4Var;
        this.b = jw7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        gt4 gt4Var = this.a;
        return this.b.compare(gt4Var.apply(obj), gt4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d61) {
                d61 d61Var = (d61) obj;
                if (this.a.equals(d61Var.a) && this.b.equals(d61Var.b)) {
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
