package defpackage;

import java.io.Serializable;
public final class owd extends rvd implements Serializable {
    public final rvd a;

    public owd(rvd rvdVar) {
        this.a = rvdVar;
    }

    @Override
    public final rvd a() {
        return this.a;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof owd) {
            return this.a.equals(((owd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
