package defpackage;

import java.util.Set;
public abstract class nrf extends fjd implements Set {
    public transient npf f;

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

    public final npf l() {
        npf npfVar = this.f;
        if (npfVar == null) {
            dsf dsfVar = new dsf((kfd) this);
            this.f = dsfVar;
            return dsfVar;
        }
        return npfVar;
    }
}
