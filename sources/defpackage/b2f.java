package defpackage;

import java.util.Arrays;
public final class b2f {
    public final r1f a;
    public final Integer b;

    public b2f(jpb jpbVar) {
        this.a = (r1f) jpbVar.b;
        this.b = (Integer) jpbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b2f)) {
            return false;
        }
        b2f b2fVar = (b2f) obj;
        if (q1f.a(this.a, b2fVar.a) && q1f.a(this.b, b2fVar.b) && q1f.a(null, null) && q1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
