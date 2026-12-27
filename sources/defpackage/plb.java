package defpackage;

import j$.util.Objects;
public final class plb {
    public final String a;
    public final String b;
    public final qlb c;

    public plb(String str, String str2, qlb qlbVar) {
        this.a = str;
        this.b = str2;
        this.c = qlbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof plb) {
                plb plbVar = (plb) obj;
                if (this.a.equals(plbVar.a) && this.b.equals(plbVar.b) && this.c.equals(plbVar.c)) {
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
