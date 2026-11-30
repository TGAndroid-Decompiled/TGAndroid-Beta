package defpackage;

import java.util.Arrays;
public final class tlf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public tlf(km2 km2Var) {
        this.a = (Boolean) km2Var.b;
        this.b = (Boolean) km2Var.c;
        this.c = (Boolean) km2Var.d;
        this.d = (Boolean) km2Var.e;
        this.e = (Boolean) km2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tlf)) {
            return false;
        }
        tlf tlfVar = (tlf) obj;
        if (nze.a(this.a, tlfVar.a) && nze.a(this.b, tlfVar.b) && nze.a(this.c, tlfVar.c) && nze.a(this.d, tlfVar.d) && nze.a(this.e, tlfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
