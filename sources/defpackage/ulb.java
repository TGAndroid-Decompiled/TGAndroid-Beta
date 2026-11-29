package defpackage;

import android.view.ViewGroup;
public final class ulb extends ViewGroup.MarginLayoutParams {
    public wlb a;
    public wlb b;

    public ulb() {
        super(-2, -2);
        wlb wlbVar = wlb.e;
        this.a = wlbVar;
        this.b = wlbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = wlbVar;
        this.b = wlbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ulb.class != obj.getClass()) {
            return false;
        }
        ulb ulbVar = (ulb) obj;
        if (this.b.equals(ulbVar.b) && this.a.equals(ulbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
