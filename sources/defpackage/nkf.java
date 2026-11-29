package defpackage;

import java.util.Arrays;
public final class nkf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public nkf(hn2 hn2Var) {
        this.a = (Boolean) hn2Var.b;
        this.b = (Boolean) hn2Var.c;
        this.c = (Boolean) hn2Var.d;
        this.d = (Boolean) hn2Var.e;
        this.e = (Boolean) hn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nkf)) {
            return false;
        }
        nkf nkfVar = (nkf) obj;
        if (fye.a(this.a, nkfVar.a) && fye.a(this.b, nkfVar.b) && fye.a(this.c, nkfVar.c) && fye.a(this.d, nkfVar.d) && fye.a(this.e, nkfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
