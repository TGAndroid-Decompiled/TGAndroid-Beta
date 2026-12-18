package defpackage;

import java.util.Set;
public abstract class j7g extends dzd implements Set {
    public transient j5g f;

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

    public final j5g l() {
        j5g j5gVar = this.f;
        if (j5gVar == null) {
            z7g z7gVar = new z7g((mvd) this);
            this.f = z7gVar;
            return z7gVar;
        }
        return j5gVar;
    }
}
