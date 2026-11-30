package defpackage;

import java.util.Set;
public abstract class lnd extends bmd implements Set, j$.util.Set {
    public transient smd b;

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
    public smd k() {
        smd smdVar = this.b;
        if (smdVar == null) {
            smd n = n();
            this.b = n;
            return n;
        }
        return smdVar;
    }

    public smd n() {
        Object[] array = toArray(bmd.a);
        gmd gmdVar = smd.b;
        return smd.o(array.length, array);
    }
}
