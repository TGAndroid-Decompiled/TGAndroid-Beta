package defpackage;

import java.io.Serializable;
public final class dr2 extends k08 implements Serializable {
    public final b23 a;

    public dr2(b23 b23Var) {
        this.a = b23Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof dr2) && this.a == ((dr2) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
