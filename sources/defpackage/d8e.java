package defpackage;

import java.util.Arrays;
public final class d8e {
    public final glf a;
    public final Boolean b;
    public final isf c;

    public d8e(dyd dydVar) {
        this.a = (glf) dydVar.b;
        this.b = (Boolean) dydVar.c;
        this.c = (isf) dydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d8e)) {
            return false;
        }
        d8e d8eVar = (d8e) obj;
        if (l6f.a(this.a, d8eVar.a) && l6f.a(this.b, d8eVar.b) && l6f.a(null, null) && l6f.a(this.c, d8eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
