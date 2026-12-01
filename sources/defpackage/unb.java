package defpackage;

import android.view.ViewGroup;
public final class unb extends ViewGroup.MarginLayoutParams {
    public wnb a;
    public wnb b;

    public unb() {
        super(-2, -2);
        wnb wnbVar = wnb.e;
        this.a = wnbVar;
        this.b = wnbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = wnbVar;
        this.b = wnbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || unb.class != obj.getClass()) {
            return false;
        }
        unb unbVar = (unb) obj;
        if (this.b.equals(unbVar.b) && this.a.equals(unbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
