package defpackage;

import java.util.Arrays;
public final class p7e {
    public final skf a;
    public final Boolean b;
    public final urf c;

    public p7e(pxd pxdVar) {
        this.a = (skf) pxdVar.b;
        this.b = (Boolean) pxdVar.c;
        this.c = (urf) pxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p7e)) {
            return false;
        }
        p7e p7eVar = (p7e) obj;
        if (x5f.a(this.a, p7eVar.a) && x5f.a(this.b, p7eVar.b) && x5f.a(null, null) && x5f.a(this.c, p7eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
