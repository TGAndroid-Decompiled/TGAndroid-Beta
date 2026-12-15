package defpackage;

import j$.util.Objects;
public final class ccb {
    public final String a;
    public final String b;
    public final dcb c;

    public ccb(String str, String str2, dcb dcbVar) {
        this.a = str;
        this.b = str2;
        this.c = dcbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ccb) {
                ccb ccbVar = (ccb) obj;
                if (this.a.equals(ccbVar.a) && this.b.equals(ccbVar.b) && this.c.equals(ccbVar.c)) {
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
