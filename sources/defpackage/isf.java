package defpackage;

import java.util.Arrays;
public final class isf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public isf(mo2 mo2Var) {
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
        if (!(obj instanceof isf)) {
            return false;
        }
        isf isfVar = (isf) obj;
        if (l6f.a(this.a, isfVar.a) && l6f.a(this.b, isfVar.b) && l6f.a(this.c, isfVar.c) && l6f.a(this.d, isfVar.d) && l6f.a(this.e, isfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
