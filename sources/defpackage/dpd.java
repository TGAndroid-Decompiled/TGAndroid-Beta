package defpackage;

import java.util.Set;
public abstract class dpd extends tnd implements Set, j$.util.Set {
    public transient kod b;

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
    public kod k() {
        kod kodVar = this.b;
        if (kodVar == null) {
            kod n = n();
            this.b = n;
            return n;
        }
        return kodVar;
    }

    public kod n() {
        Object[] array = toArray(tnd.a);
        ynd yndVar = kod.b;
        return kod.o(array.length, array);
    }
}
