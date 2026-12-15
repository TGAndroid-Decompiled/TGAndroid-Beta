package defpackage;

import java.util.Arrays;
public final class gsf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public gsf(mo2 mo2Var) {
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
        if (!(obj instanceof gsf)) {
            return false;
        }
        gsf gsfVar = (gsf) obj;
        if (j6f.a(this.a, gsfVar.a) && j6f.a(this.b, gsfVar.b) && j6f.a(this.c, gsfVar.c) && j6f.a(this.d, gsfVar.d) && j6f.a(this.e, gsfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
