package defpackage;

import java.util.Arrays;
public final class cxd {
    public final y0f a;
    public final Boolean b;
    public final k5f c;

    public cxd(dvd dvdVar) {
        this.a = (y0f) dvdVar.b;
        this.b = (Boolean) dvdVar.c;
        this.c = (k5f) dvdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cxd)) {
            return false;
        }
        cxd cxdVar = (cxd) obj;
        if (fye.a(this.a, cxdVar.a) && fye.a(this.b, cxdVar.b) && fye.a(null, null) && fye.a(this.c, cxdVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
