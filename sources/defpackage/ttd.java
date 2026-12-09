package defpackage;

import java.util.Set;
public abstract class ttd extends ksd implements Set, j$.util.Set {
    public transient btd b;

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
    public btd k() {
        btd btdVar = this.b;
        if (btdVar == null) {
            btd n = n();
            this.b = n;
            return n;
        }
        return btdVar;
    }

    public btd n() {
        Object[] array = toArray(ksd.a);
        psd psdVar = btd.b;
        return btd.o(array.length, array);
    }
}
