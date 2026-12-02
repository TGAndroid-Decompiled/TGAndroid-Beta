package defpackage;

import android.view.ViewGroup;
public final class rob extends ViewGroup.MarginLayoutParams {
    public tob a;
    public tob b;

    public rob() {
        super(-2, -2);
        tob tobVar = tob.e;
        this.a = tobVar;
        this.b = tobVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = tobVar;
        this.b = tobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rob.class != obj.getClass()) {
            return false;
        }
        rob robVar = (rob) obj;
        if (this.b.equals(robVar.b) && this.a.equals(robVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
