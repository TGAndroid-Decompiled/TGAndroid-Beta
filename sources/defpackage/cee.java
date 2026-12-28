package defpackage;

import android.view.ViewGroup;
public final class cee extends ViewGroup.MarginLayoutParams {
    public eee a;
    public eee b;

    public cee() {
        super(-2, -2);
        eee eeeVar = eee.e;
        this.a = eeeVar;
        this.b = eeeVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = eeeVar;
        this.b = eeeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cee.class != obj.getClass()) {
            return false;
        }
        cee ceeVar = (cee) obj;
        if (this.b.equals(ceeVar.b) && this.a.equals(ceeVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
