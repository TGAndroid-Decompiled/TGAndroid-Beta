package defpackage;

import java.util.Set;
public abstract class dqd extends uod implements Set, j$.util.Set {
    public transient lpd b;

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
    public lpd k() {
        lpd lpdVar = this.b;
        if (lpdVar == null) {
            lpd n = n();
            this.b = n;
            return n;
        }
        return lpdVar;
    }

    public lpd n() {
        Object[] array = toArray(uod.a);
        zod zodVar = lpd.b;
        return lpd.o(array.length, array);
    }
}
