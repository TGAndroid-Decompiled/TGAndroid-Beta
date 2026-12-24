package defpackage;

import java.util.Arrays;
public final class hjf {
    public final xif a;
    public final Integer b;

    public hjf(e6b e6bVar) {
        this.a = (xif) e6bVar.b;
        this.b = (Integer) e6bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hjf)) {
            return false;
        }
        hjf hjfVar = (hjf) obj;
        if (tjf.a(this.a, hjfVar.a) && tjf.a(this.b, hjfVar.b) && tjf.a(null, null) && tjf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
