package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class tp2 extends g08 implements Serializable {
    public final Comparator a;

    public tp2(Comparator comparator) {
        comparator.getClass();
        this.a = comparator;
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
        if (obj instanceof tp2) {
            return this.a.equals(((tp2) obj).a);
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
