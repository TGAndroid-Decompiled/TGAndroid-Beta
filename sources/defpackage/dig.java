package defpackage;

import java.util.Set;
public abstract class dig extends sgg implements Set, j$.util.Set {
    public transient khg b;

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
    public khg k() {
        khg khgVar = this.b;
        if (khgVar == null) {
            khg n = n();
            this.b = n;
            return n;
        }
        return khgVar;
    }

    public khg n() {
        Object[] array = toArray(sgg.a);
        xgg xggVar = khg.b;
        return khg.o(array.length, array);
    }
}
