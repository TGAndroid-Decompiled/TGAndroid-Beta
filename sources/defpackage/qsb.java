package defpackage;

import android.view.ViewGroup;
public final class qsb extends ViewGroup.MarginLayoutParams {
    public ssb a;
    public ssb b;

    public qsb() {
        super(-2, -2);
        ssb ssbVar = ssb.e;
        this.a = ssbVar;
        this.b = ssbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = ssbVar;
        this.b = ssbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qsb.class != obj.getClass()) {
            return false;
        }
        qsb qsbVar = (qsb) obj;
        if (this.b.equals(qsbVar.b) && this.a.equals(qsbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
