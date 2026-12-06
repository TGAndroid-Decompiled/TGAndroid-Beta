package defpackage;

import java.io.Serializable;
public final class lzd extends oyd implements Serializable {
    public final oyd a;

    public lzd(oyd oydVar) {
        this.a = oydVar;
    }

    @Override
    public final oyd a() {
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
        if (obj instanceof lzd) {
            return this.a.equals(((lzd) obj).a);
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
