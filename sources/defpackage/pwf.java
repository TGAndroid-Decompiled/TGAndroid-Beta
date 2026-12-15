package defpackage;

import java.util.Set;
public abstract class pwf extends hod implements Set {
    public transient puf f;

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

    public final puf l() {
        puf pufVar = this.f;
        if (pufVar == null) {
            fxf fxfVar = new fxf((mkd) this);
            this.f = fxfVar;
            return fxfVar;
        }
        return pufVar;
    }
}
