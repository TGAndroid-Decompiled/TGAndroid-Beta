package defpackage;

import java.util.Arrays;
public final class jfh {
    public final gfh a;
    public final Integer b;

    public jfh(l8b l8bVar) {
        this.a = (gfh) l8bVar.b;
        this.b = (Integer) l8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jfh)) {
            return false;
        }
        jfh jfhVar = (jfh) obj;
        if (a3h.a(this.a, jfhVar.a) && a3h.a(this.b, jfhVar.b) && a3h.a(null, null) && a3h.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
