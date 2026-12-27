package defpackage;

import java.util.Set;
public abstract class vrf extends lqf implements Set, j$.util.Set {
    public transient crf b;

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
    public crf k() {
        crf crfVar = this.b;
        if (crfVar == null) {
            crf n = n();
            this.b = n;
            return n;
        }
        return crfVar;
    }

    public crf n() {
        Object[] array = toArray(lqf.a);
        qqf qqfVar = crf.b;
        return crf.o(array.length, array);
    }
}
