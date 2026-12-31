package defpackage;

import java.util.Arrays;
public final class tpi {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public tpi(hm2 hm2Var) {
        this.a = (Boolean) hm2Var.b;
        this.b = (Boolean) hm2Var.c;
        this.c = (Boolean) hm2Var.d;
        this.d = (Boolean) hm2Var.e;
        this.e = (Boolean) hm2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tpi)) {
            return false;
        }
        tpi tpiVar = (tpi) obj;
        if (t5i.a(this.a, tpiVar.a) && t5i.a(this.b, tpiVar.b) && t5i.a(this.c, tpiVar.c) && t5i.a(this.d, tpiVar.d) && t5i.a(this.e, tpiVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
