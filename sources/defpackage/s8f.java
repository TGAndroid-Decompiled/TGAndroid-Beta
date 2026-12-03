package defpackage;

import java.util.Arrays;
public final class s8f {
    public final Float a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s8f)) {
            return false;
        }
        s8f s8fVar = (s8f) obj;
        if (p1f.a(null, null) && p1f.a(this.a, s8fVar.a) && p1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, this.a, null});
    }
}
