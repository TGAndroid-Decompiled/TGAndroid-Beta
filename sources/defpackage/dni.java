package defpackage;

import java.util.Set;
public abstract class dni extends afg implements Set {
    public transient dli f;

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

    public final dli l() {
        dli dliVar = this.f;
        if (dliVar == null) {
            tni tniVar = new tni((hbg) this);
            this.f = tniVar;
            return tniVar;
        }
        return dliVar;
    }
}
