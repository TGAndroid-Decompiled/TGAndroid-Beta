package defpackage;

import java.util.Arrays;
public final class p4f {
    public final f4f a;
    public final Integer b;

    public p4f(yxa yxaVar) {
        this.a = (f4f) yxaVar.b;
        this.b = (Integer) yxaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p4f)) {
            return false;
        }
        p4f p4fVar = (p4f) obj;
        if (m4f.a(this.a, p4fVar.a) && m4f.a(this.b, p4fVar.b) && m4f.a(null, null) && m4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
