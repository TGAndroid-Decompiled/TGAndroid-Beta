package defpackage;

import java.util.Arrays;
public final class j4e {
    public final e8f a;
    public final Boolean b;
    public final qcf c;

    public j4e(pxd pxdVar) {
        this.a = (e8f) pxdVar.b;
        this.b = (Boolean) pxdVar.c;
        this.c = (qcf) pxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j4e)) {
            return false;
        }
        j4e j4eVar = (j4e) obj;
        if (x5f.a(this.a, j4eVar.a) && x5f.a(this.b, j4eVar.b) && x5f.a(null, null) && x5f.a(this.c, j4eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
