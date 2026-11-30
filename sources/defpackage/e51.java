package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class e51 extends aw7 implements Serializable {
    public final bt4 a;
    public final aw7 b;

    public e51(bt4 bt4Var, aw7 aw7Var) {
        this.a = bt4Var;
        this.b = aw7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        bt4 bt4Var = this.a;
        return this.b.compare(bt4Var.apply(obj), bt4Var.apply(obj2));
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
