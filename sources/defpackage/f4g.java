package defpackage;

import java.util.Arrays;
public final class f4g {
    public final ghh a;
    public final Boolean b;
    public final goh c;

    public f4g(nof nofVar) {
        this.a = (ghh) nofVar.b;
        this.b = (Boolean) nofVar.c;
        this.c = (goh) nofVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f4g)) {
            return false;
        }
        f4g f4gVar = (f4g) obj;
        if (a3h.a(this.a, f4gVar.a) && a3h.a(this.b, f4gVar.b) && a3h.a(null, null) && a3h.a(this.c, f4gVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
