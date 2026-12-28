package defpackage;

import java.util.Arrays;
public final class frg {
    public final zuh a;
    public final Boolean b;
    public final mzh c;

    public frg(y7g y7gVar) {
        this.a = (zuh) y7gVar.b;
        this.b = (Boolean) y7gVar.c;
        this.c = (mzh) y7gVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof frg)) {
            return false;
        }
        frg frgVar = (frg) obj;
        if (tth.a(this.a, frgVar.a) && tth.a(this.b, frgVar.b) && tth.a(null, null) && tth.a(this.c, frgVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
