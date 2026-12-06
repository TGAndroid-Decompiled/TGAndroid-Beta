package defpackage;

import android.view.ViewGroup;
public final class mqb extends ViewGroup.MarginLayoutParams {
    public oqb a;
    public oqb b;

    public mqb() {
        super(-2, -2);
        oqb oqbVar = oqb.e;
        this.a = oqbVar;
        this.b = oqbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = oqbVar;
        this.b = oqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mqb.class != obj.getClass()) {
            return false;
        }
        mqb mqbVar = (mqb) obj;
        if (this.b.equals(mqbVar.b) && this.a.equals(mqbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
