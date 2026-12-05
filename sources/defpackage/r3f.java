package defpackage;

import java.util.Arrays;
public final class r3f {
    public final h3f a;
    public final Integer b;

    public r3f(wqb wqbVar) {
        this.a = (h3f) wqbVar.b;
        this.b = (Integer) wqbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3f)) {
            return false;
        }
        r3f r3fVar = (r3f) obj;
        if (k3f.a(this.a, r3fVar.a) && k3f.a(this.b, r3fVar.b) && k3f.a(null, null) && k3f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
