package defpackage;

import j$.util.Objects;
import java.io.Serializable;
public final class l61 extends g08 implements Serializable {
    public final ru4 a;
    public final g08 b;

    public l61(ru4 ru4Var, g08 g08Var) {
        this.a = ru4Var;
        this.b = g08Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        ru4 ru4Var = this.a;
        return this.b.compare(ru4Var.apply(obj), ru4Var.apply(obj2));
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l61) {
                l61 l61Var = (l61) obj;
                if (this.a.equals(l61Var.a) && this.b.equals(l61Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
