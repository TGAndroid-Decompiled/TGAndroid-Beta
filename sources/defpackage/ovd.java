package defpackage;

import java.util.Set;
public abstract class ovd extends fud implements Set, j$.util.Set {
    public transient wud b;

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
    public wud k() {
        wud wudVar = this.b;
        if (wudVar == null) {
            wud n = n();
            this.b = n;
            return n;
        }
        return wudVar;
    }

    public wud n() {
        Object[] array = toArray(fud.a);
        kud kudVar = wud.b;
        return wud.o(array.length, array);
    }
}
