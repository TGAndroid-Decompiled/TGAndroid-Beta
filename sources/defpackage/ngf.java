package defpackage;

import java.util.Arrays;
public final class ngf {
    public final kgf a;
    public final Integer b;

    public ngf(dkb dkbVar) {
        this.a = (kgf) dkbVar.b;
        this.b = (Integer) dkbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ngf)) {
            return false;
        }
        ngf ngfVar = (ngf) obj;
        if (k3f.a(this.a, ngfVar.a) && k3f.a(this.b, ngfVar.b) && k3f.a(null, null) && k3f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
