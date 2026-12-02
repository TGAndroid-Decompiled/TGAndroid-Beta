package defpackage;

import java.util.Arrays;
public final class l0e {
    public final g4f a;
    public final Boolean b;
    public final t8f c;

    public l0e(nyd nydVar) {
        this.a = (g4f) nydVar.b;
        this.b = (Boolean) nydVar.c;
        this.c = (t8f) nydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0e)) {
            return false;
        }
        l0e l0eVar = (l0e) obj;
        if (q1f.a(this.a, l0eVar.a) && q1f.a(this.b, l0eVar.b) && q1f.a(null, null) && q1f.a(this.c, l0eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
