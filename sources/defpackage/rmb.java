package defpackage;

import android.view.ViewGroup;
public final class rmb extends ViewGroup.MarginLayoutParams {
    public tmb a;
    public tmb b;

    public rmb() {
        super(-2, -2);
        tmb tmbVar = tmb.e;
        this.a = tmbVar;
        this.b = tmbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = tmbVar;
        this.b = tmbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rmb.class != obj.getClass()) {
            return false;
        }
        rmb rmbVar = (rmb) obj;
        if (this.b.equals(rmbVar.b) && this.a.equals(rmbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
