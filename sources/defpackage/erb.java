package defpackage;

import android.view.ViewGroup;
public final class erb extends ViewGroup.MarginLayoutParams {
    public grb a;
    public grb b;

    public erb() {
        super(-2, -2);
        grb grbVar = grb.e;
        this.a = grbVar;
        this.b = grbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = grbVar;
        this.b = grbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || erb.class != obj.getClass()) {
            return false;
        }
        erb erbVar = (erb) obj;
        if (this.b.equals(erbVar.b) && this.a.equals(erbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
