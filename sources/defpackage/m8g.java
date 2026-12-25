package defpackage;

import java.util.Set;
public abstract class m8g extends i0e implements Set {
    public transient m6g f;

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

    public final m6g l() {
        m6g m6gVar = this.f;
        if (m6gVar == null) {
            c9g c9gVar = new c9g((rwd) this);
            this.f = c9gVar;
            return c9gVar;
        }
        return m6gVar;
    }
}
