package defpackage;

import java.util.Arrays;
public final class o1e {
    public final sef a;
    public final Boolean b;
    public final tlf c;

    public o1e(jwd jwdVar) {
        this.a = (sef) jwdVar.b;
        this.b = (Boolean) jwdVar.c;
        this.c = (tlf) jwdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o1e)) {
            return false;
        }
        o1e o1eVar = (o1e) obj;
        if (nze.a(this.a, o1eVar.a) && nze.a(this.b, o1eVar.b) && nze.a(null, null) && nze.a(this.c, o1eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
