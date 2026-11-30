package defpackage;

import android.view.ViewGroup;
public final class jlb extends ViewGroup.MarginLayoutParams {
    public llb a;
    public llb b;

    public jlb() {
        super(-2, -2);
        llb llbVar = llb.e;
        this.a = llbVar;
        this.b = llbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = llbVar;
        this.b = llbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jlb.class != obj.getClass()) {
            return false;
        }
        jlb jlbVar = (jlb) obj;
        if (this.b.equals(jlbVar.b) && this.a.equals(jlbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
