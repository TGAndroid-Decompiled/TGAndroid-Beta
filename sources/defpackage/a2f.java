package defpackage;

import java.util.Arrays;
public final class a2f {
    public final q1f a;
    public final Integer b;

    public a2f(jpb jpbVar) {
        this.a = (q1f) jpbVar.b;
        this.b = (Integer) jpbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a2f)) {
            return false;
        }
        a2f a2fVar = (a2f) obj;
        if (p1f.a(this.a, a2fVar.a) && p1f.a(this.b, a2fVar.b) && p1f.a(null, null) && p1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
