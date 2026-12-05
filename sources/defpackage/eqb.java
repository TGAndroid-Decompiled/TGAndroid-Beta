package defpackage;

import android.view.ViewGroup;
public final class eqb extends ViewGroup.MarginLayoutParams {
    public gqb a;
    public gqb b;

    public eqb() {
        super(-2, -2);
        gqb gqbVar = gqb.e;
        this.a = gqbVar;
        this.b = gqbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = gqbVar;
        this.b = gqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eqb.class != obj.getClass()) {
            return false;
        }
        eqb eqbVar = (eqb) obj;
        if (this.b.equals(eqbVar.b) && this.a.equals(eqbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
