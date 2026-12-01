package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class p51 extends my7 implements Serializable {
    public final cu4 a;
    public final my7 b;

    public p51(cu4 cu4Var, my7 my7Var) {
        this.a = cu4Var;
        this.b = my7Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        cu4 cu4Var = this.a;
        return this.b.compare(cu4Var.apply(obj), cu4Var.apply(obj2));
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
