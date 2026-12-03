package defpackage;

import java.util.Set;
public abstract class grd extends xpd implements Set, j$.util.Set {
    public transient oqd b;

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
    public oqd k() {
        oqd oqdVar = this.b;
        if (oqdVar == null) {
            oqd n = n();
            this.b = n;
            return n;
        }
        return oqdVar;
    }

    public oqd n() {
        Object[] array = toArray(xpd.a);
        cqd cqdVar = oqd.b;
        return oqd.o(array.length, array);
    }
}
