package defpackage;

import java.util.Set;
public abstract class czd extends sxd implements Set, j$.util.Set {
    public transient jyd b;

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
    public jyd k() {
        jyd jydVar = this.b;
        if (jydVar == null) {
            jyd n = n();
            this.b = n;
            return n;
        }
        return jydVar;
    }

    public jyd n() {
        Object[] array = toArray(sxd.a);
        xxd xxdVar = jyd.b;
        return jyd.o(array.length, array);
    }
}
