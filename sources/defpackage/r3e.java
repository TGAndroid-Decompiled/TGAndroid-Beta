package defpackage;

import java.util.Arrays;
public final class r3e {
    public final vgf a;
    public final Boolean b;
    public final wnf c;

    public r3e(nyd nydVar) {
        this.a = (vgf) nydVar.b;
        this.b = (Boolean) nydVar.c;
        this.c = (wnf) nydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3e)) {
            return false;
        }
        r3e r3eVar = (r3e) obj;
        if (q1f.a(this.a, r3eVar.a) && q1f.a(this.b, r3eVar.b) && q1f.a(null, null) && q1f.a(this.c, r3eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
