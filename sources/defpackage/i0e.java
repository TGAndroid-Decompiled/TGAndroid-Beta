package defpackage;

import java.util.Arrays;
public final class i0e {
    public final mdf a;
    public final Boolean b;
    public final nkf c;

    public i0e(dvd dvdVar) {
        this.a = (mdf) dvdVar.b;
        this.b = (Boolean) dvdVar.c;
        this.c = (nkf) dvdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i0e)) {
            return false;
        }
        i0e i0eVar = (i0e) obj;
        if (fye.a(this.a, i0eVar.a) && fye.a(this.b, i0eVar.b) && fye.a(null, null) && fye.a(this.c, i0eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
