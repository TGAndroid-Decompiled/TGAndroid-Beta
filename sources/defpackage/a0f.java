package defpackage;

import java.util.Arrays;
public final class a0f {
    public final qze a;
    public final Integer b;

    public a0f(gbb gbbVar) {
        this.a = (qze) gbbVar.b;
        this.b = (Integer) gbbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0f)) {
            return false;
        }
        a0f a0fVar = (a0f) obj;
        if (nze.a(this.a, a0fVar.a) && nze.a(this.b, a0fVar.b) && nze.a(null, null) && nze.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
