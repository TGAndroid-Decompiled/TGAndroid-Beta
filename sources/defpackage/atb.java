package defpackage;

import android.view.ViewGroup;
public final class atb extends ViewGroup.MarginLayoutParams {
    public ctb a;
    public ctb b;

    public atb() {
        super(-2, -2);
        ctb ctbVar = ctb.e;
        this.a = ctbVar;
        this.b = ctbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = ctbVar;
        this.b = ctbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || atb.class != obj.getClass()) {
            return false;
        }
        atb atbVar = (atb) obj;
        if (this.b.equals(atbVar.b) && this.a.equals(atbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
