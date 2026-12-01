package defpackage;

import java.util.Set;
public abstract class hqd extends yod implements Set, j$.util.Set {
    public transient ppd b;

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
    public ppd k() {
        ppd ppdVar = this.b;
        if (ppdVar == null) {
            ppd n = n();
            this.b = n;
            return n;
        }
        return ppdVar;
    }

    public ppd n() {
        Object[] array = toArray(yod.a);
        dpd dpdVar = ppd.b;
        return ppd.o(array.length, array);
    }
}
