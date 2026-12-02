package defpackage;

import java.util.Set;
public abstract class hrd extends ypd implements Set, j$.util.Set {
    public transient pqd b;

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
    public pqd k() {
        pqd pqdVar = this.b;
        if (pqdVar == null) {
            pqd n = n();
            this.b = n;
            return n;
        }
        return pqdVar;
    }

    public pqd n() {
        Object[] array = toArray(ypd.a);
        dqd dqdVar = pqd.b;
        return pqd.o(array.length, array);
    }
}
