package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p51 extends ly7 implements Serializable {
    public final du4 a;
    public final ly7 b;

    public p51(du4 du4Var, ly7 ly7Var) {
        this.a = du4Var;
        this.b = ly7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        du4 du4Var = this.a;
        return this.b.compare(du4Var.apply(obj), du4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof p51) {
                p51 p51Var = (p51) obj;
                if (this.a.equals(p51Var.a) && this.b.equals(p51Var.b)) {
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
