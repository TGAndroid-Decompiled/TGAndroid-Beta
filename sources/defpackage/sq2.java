package defpackage;

import java.io.Serializable;
public final class sq2 extends jw7 implements Serializable {
    public final k13 a;

    public sq2(k13 k13Var) {
        this.a = k13Var;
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
        if ((obj instanceof sq2) && this.a == ((sq2) obj).a) {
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
