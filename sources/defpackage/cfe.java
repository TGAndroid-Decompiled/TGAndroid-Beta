package defpackage;

import java.util.Arrays;
public final class cfe {
    public final zif a;
    public final Boolean b;
    public final knf c;

    public cfe(r2e r2eVar) {
        this.a = (zif) r2eVar.b;
        this.b = (Boolean) r2eVar.c;
        this.c = (knf) r2eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cfe)) {
            return false;
        }
        cfe cfeVar = (cfe) obj;
        if (ghf.a(this.a, cfeVar.a) && ghf.a(this.b, cfeVar.b) && ghf.a(null, null) && ghf.a(this.c, cfeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
