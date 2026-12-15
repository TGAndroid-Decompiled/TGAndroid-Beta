package defpackage;

import java.util.Arrays;
public final class gjf {
    public final djf a;
    public final Integer b;

    public gjf(qgc qgcVar) {
        this.a = (djf) qgcVar.b;
        this.b = (Integer) qgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gjf)) {
            return false;
        }
        gjf gjfVar = (gjf) obj;
        if (h6f.a(this.a, gjfVar.a) && h6f.a(this.b, gjfVar.b) && h6f.a(null, null) && h6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
