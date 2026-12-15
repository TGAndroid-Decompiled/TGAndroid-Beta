package defpackage;

import android.view.ViewGroup;
public final class dtb extends ViewGroup.MarginLayoutParams {
    public ftb a;
    public ftb b;

    public dtb() {
        super(-2, -2);
        ftb ftbVar = ftb.e;
        this.a = ftbVar;
        this.b = ftbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = ftbVar;
        this.b = ftbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dtb.class != obj.getClass()) {
            return false;
        }
        dtb dtbVar = (dtb) obj;
        if (this.b.equals(dtbVar.b) && this.a.equals(dtbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
