package defpackage;

import j$.util.Objects;
public final class dcb {
    public final String a;
    public final String b;
    public final ecb c;

    public dcb(String str, String str2, ecb ecbVar) {
        this.a = str;
        this.b = str2;
        this.c = ecbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dcb) {
                dcb dcbVar = (dcb) obj;
                if (this.a.equals(dcbVar.a) && this.b.equals(dcbVar.b) && this.c.equals(dcbVar.c)) {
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
