package defpackage;

import java.util.Arrays;
public final class c1f {
    public final s0f a;
    public final Integer b;

    public c1f(whb whbVar) {
        this.a = (s0f) whbVar.b;
        this.b = (Integer) whbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c1f)) {
            return false;
        }
        c1f c1fVar = (c1f) obj;
        if (r0f.a(this.a, c1fVar.a) && r0f.a(this.b, c1fVar.b) && r0f.a(null, null) && r0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
