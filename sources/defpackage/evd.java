package defpackage;

import java.util.Set;
public abstract class evd extends vtd implements Set, j$.util.Set {
    public transient mud b;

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
    public mud k() {
        mud mudVar = this.b;
        if (mudVar == null) {
            mud n = n();
            this.b = n;
            return n;
        }
        return mudVar;
    }

    public mud n() {
        Object[] array = toArray(vtd.a);
        aud audVar = mud.b;
        return mud.o(array.length, array);
    }
}
