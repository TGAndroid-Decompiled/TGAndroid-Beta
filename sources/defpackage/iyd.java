package defpackage;

import java.util.Arrays;
public final class iyd {
    public final f2f a;
    public final Boolean b;
    public final q6f c;

    public iyd(jwd jwdVar) {
        this.a = (f2f) jwdVar.b;
        this.b = (Boolean) jwdVar.c;
        this.c = (q6f) jwdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iyd)) {
            return false;
        }
        iyd iydVar = (iyd) obj;
        if (nze.a(this.a, iydVar.a) && nze.a(this.b, iydVar.b) && nze.a(null, null) && nze.a(this.c, iydVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
