package defpackage;

import java.util.Arrays;
public final class esf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public esf(mo2 mo2Var) {
        this.a = (Boolean) mo2Var.b;
        this.b = (Boolean) mo2Var.c;
        this.c = (Boolean) mo2Var.d;
        this.d = (Boolean) mo2Var.e;
        this.e = (Boolean) mo2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof esf)) {
            return false;
        }
        esf esfVar = (esf) obj;
        if (h6f.a(this.a, esfVar.a) && h6f.a(this.b, esfVar.b) && h6f.a(this.c, esfVar.c) && h6f.a(this.d, esfVar.d) && h6f.a(this.e, esfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
