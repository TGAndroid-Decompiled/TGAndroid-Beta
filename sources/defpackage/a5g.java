package defpackage;

import java.util.Arrays;
public final class a5g {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public a5g(rq2 rq2Var) {
        this.a = (Boolean) rq2Var.b;
        this.b = (Boolean) rq2Var.c;
        this.c = (Boolean) rq2Var.d;
        this.d = (Boolean) rq2Var.e;
        this.e = (Boolean) rq2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a5g)) {
            return false;
        }
        a5g a5gVar = (a5g) obj;
        if (tjf.a(this.a, a5gVar.a) && tjf.a(this.b, a5gVar.b) && tjf.a(this.c, a5gVar.c) && tjf.a(this.d, a5gVar.d) && tjf.a(this.e, a5gVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
