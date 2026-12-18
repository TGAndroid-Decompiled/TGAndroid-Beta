package defpackage;

import java.util.Arrays;
public final class jie {
    public final nvf a;
    public final Boolean b;
    public final o2g c;

    public jie(r2e r2eVar) {
        this.a = (nvf) r2eVar.b;
        this.b = (Boolean) r2eVar.c;
        this.c = (o2g) r2eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jie)) {
            return false;
        }
        jie jieVar = (jie) obj;
        if (ghf.a(this.a, jieVar.a) && ghf.a(this.b, jieVar.b) && ghf.a(null, null) && ghf.a(this.c, jieVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
