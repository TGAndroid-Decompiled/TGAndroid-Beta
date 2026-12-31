package defpackage;

import java.util.Set;
public abstract class mtg extends csg implements Set, j$.util.Set {
    public transient tsg b;

    @Override
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int i;
        int i2 = 0;
        for (Object obj : this) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }

    @Override
    public tsg k() {
        tsg tsgVar = this.b;
        if (tsgVar == null) {
            tsg n = n();
            this.b = n;
            return n;
        }
        return tsgVar;
    }

    public tsg n() {
        Object[] array = toArray(csg.a);
        hsg hsgVar = tsg.b;
        return tsg.o(array.length, array);
    }
}
