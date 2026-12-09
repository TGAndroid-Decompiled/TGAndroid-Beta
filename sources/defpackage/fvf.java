package defpackage;

import java.util.Set;
public abstract class fvf extends wmd implements Set {
    public transient etf f;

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

    public final etf l() {
        etf etfVar = this.f;
        if (etfVar == null) {
            vvf vvfVar = new vvf((ajd) this);
            this.f = vvfVar;
            return vvfVar;
        }
        return etfVar;
    }
}
