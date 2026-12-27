package defpackage;

import java.util.Arrays;
public final class n2h {
    public final d2h a;
    public final Integer b;

    public n2h(x5b x5bVar) {
        this.a = (d2h) x5bVar.b;
        this.b = (Integer) x5bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n2h)) {
            return false;
        }
        n2h n2hVar = (n2h) obj;
        if (a3h.a(this.a, n2hVar.a) && a3h.a(this.b, n2hVar.b) && a3h.a(null, null) && a3h.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
