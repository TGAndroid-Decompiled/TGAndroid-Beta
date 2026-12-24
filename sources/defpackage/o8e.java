package defpackage;

import java.util.Set;
public abstract class o8e extends e7e implements Set, j$.util.Set {
    public transient v7e b;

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
    public v7e k() {
        v7e v7eVar = this.b;
        if (v7eVar == null) {
            v7e n = n();
            this.b = n;
            return n;
        }
        return v7eVar;
    }

    public v7e n() {
        Object[] array = toArray(e7e.a);
        j7e j7eVar = v7e.b;
        return v7e.o(array.length, array);
    }
}
