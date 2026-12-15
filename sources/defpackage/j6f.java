package defpackage;

import java.util.Arrays;
public final class j6f {
    public final z5f a;
    public final Integer b;

    public j6f(eza ezaVar) {
        this.a = (z5f) ezaVar.b;
        this.b = (Integer) ezaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j6f)) {
            return false;
        }
        j6f j6fVar = (j6f) obj;
        if (h6f.a(this.a, j6fVar.a) && h6f.a(this.b, j6fVar.b) && h6f.a(null, null) && h6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
