package defpackage;

import java.util.Arrays;
public final class k0e {
    public final f4f a;
    public final Boolean b;
    public final s8f c;

    public k0e(myd mydVar) {
        this.a = (f4f) mydVar.b;
        this.b = (Boolean) mydVar.c;
        this.c = (s8f) mydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k0e)) {
            return false;
        }
        k0e k0eVar = (k0e) obj;
        if (p1f.a(this.a, k0eVar.a) && p1f.a(this.b, k0eVar.b) && p1f.a(null, null) && p1f.a(this.c, k0eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
