package defpackage;

import java.util.Arrays;
public final class n6f {
    public final d6f a;
    public final Integer b;

    public n6f(hza hzaVar) {
        this.a = (d6f) hzaVar.b;
        this.b = (Integer) hzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n6f)) {
            return false;
        }
        n6f n6fVar = (n6f) obj;
        if (l6f.a(this.a, n6fVar.a) && l6f.a(this.b, n6fVar.b) && l6f.a(null, null) && l6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
