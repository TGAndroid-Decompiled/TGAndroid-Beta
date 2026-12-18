package defpackage;

import java.util.Arrays;
public final class qtf {
    public final ntf a;
    public final Integer b;

    public qtf(iga igaVar) {
        this.a = (ntf) igaVar.b;
        this.b = (Integer) igaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qtf)) {
            return false;
        }
        qtf qtfVar = (qtf) obj;
        if (ghf.a(this.a, qtfVar.a) && ghf.a(this.b, qtfVar.b) && ghf.a(null, null) && ghf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
