package defpackage;

import android.view.ViewGroup;
public final class jvb extends ViewGroup.MarginLayoutParams {
    public lvb a;
    public lvb b;

    public jvb() {
        super(-2, -2);
        lvb lvbVar = lvb.e;
        this.a = lvbVar;
        this.b = lvbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = lvbVar;
        this.b = lvbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jvb.class != obj.getClass()) {
            return false;
        }
        jvb jvbVar = (jvb) obj;
        if (this.b.equals(jvbVar.b) && this.a.equals(jvbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
