package defpackage;

import java.util.Arrays;
public final class g4f {
    public final w3f a;
    public final Integer b;

    public g4f(sxa sxaVar) {
        this.a = (w3f) sxaVar.b;
        this.b = (Integer) sxaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g4f)) {
            return false;
        }
        g4f g4fVar = (g4f) obj;
        if (d4f.a(this.a, g4fVar.a) && d4f.a(this.b, g4fVar.b) && d4f.a(null, null) && d4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
