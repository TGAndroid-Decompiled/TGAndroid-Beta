package defpackage;

import java.util.Set;
public abstract class qvd extends hud implements Set, j$.util.Set {
    public transient yud b;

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
    public yud k() {
        yud yudVar = this.b;
        if (yudVar == null) {
            yud n = n();
            this.b = n;
            return n;
        }
        return yudVar;
    }

    public yud n() {
        Object[] array = toArray(hud.a);
        mud mudVar = yud.b;
        return yud.o(array.length, array);
    }
}
