package defpackage;

import java.util.Arrays;
public final class o2g {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public o2g(pp2 pp2Var) {
        this.a = (Boolean) pp2Var.b;
        this.b = (Boolean) pp2Var.c;
        this.c = (Boolean) pp2Var.d;
        this.d = (Boolean) pp2Var.e;
        this.e = (Boolean) pp2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o2g)) {
            return false;
        }
        o2g o2gVar = (o2g) obj;
        if (ghf.a(this.a, o2gVar.a) && ghf.a(this.b, o2gVar.b) && ghf.a(this.c, o2gVar.c) && ghf.a(this.d, o2gVar.d) && ghf.a(this.e, o2gVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
