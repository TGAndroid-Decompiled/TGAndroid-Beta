package defpackage;

import j$.util.Objects;
public final class nab {
    public final String a;
    public final String b;
    public final oab c;

    public nab(String str, String str2, oab oabVar) {
        this.a = str;
        this.b = str2;
        this.c = oabVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof nab) {
                nab nabVar = (nab) obj;
                if (this.a.equals(nabVar.a) && this.b.equals(nabVar.b) && this.c.equals(nabVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
