package defpackage;

import java.util.Set;
public abstract class f7e extends v5e implements Set, j$.util.Set {
    public transient m6e b;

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
    public m6e k() {
        m6e m6eVar = this.b;
        if (m6eVar == null) {
            m6e n = n();
            this.b = n;
            return n;
        }
        return m6eVar;
    }

    public m6e n() {
        Object[] array = toArray(v5e.a);
        a6e a6eVar = m6e.b;
        return m6e.o(array.length, array);
    }
}
