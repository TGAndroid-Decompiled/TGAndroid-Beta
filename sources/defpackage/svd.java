package defpackage;

import java.util.Set;
public abstract class svd extends jud implements Set, j$.util.Set {
    public transient avd b;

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
    public avd k() {
        avd avdVar = this.b;
        if (avdVar == null) {
            avd n = n();
            this.b = n;
            return n;
        }
        return avdVar;
    }

    public avd n() {
        Object[] array = toArray(jud.a);
        oud oudVar = avd.b;
        return avd.o(array.length, array);
    }
}
