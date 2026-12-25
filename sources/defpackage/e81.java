package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class e81 extends x98 implements Serializable {
    public final k15 a;
    public final x98 b;

    public e81(k15 k15Var, x98 x98Var) {
        this.a = k15Var;
        this.b = x98Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        k15 k15Var = this.a;
        return this.b.compare(k15Var.apply(obj), k15Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e81) {
                e81 e81Var = (e81) obj;
                if (this.a.equals(e81Var.a) && this.b.equals(e81Var.b)) {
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
