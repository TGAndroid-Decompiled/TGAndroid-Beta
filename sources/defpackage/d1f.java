package defpackage;

import java.util.Arrays;
public final class d1f {
    public final t0f a;
    public final Integer b;

    public d1f(xhb xhbVar) {
        this.a = (t0f) xhbVar.b;
        this.b = (Integer) xhbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d1f)) {
            return false;
        }
        d1f d1fVar = (d1f) obj;
        if (s0f.a(this.a, d1fVar.a) && s0f.a(this.b, d1fVar.b) && s0f.a(null, null) && s0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
