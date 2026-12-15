package defpackage;

import j$.util.Objects;
public final class fcb {
    public final String a;
    public final String b;
    public final gcb c;

    public fcb(String str, String str2, gcb gcbVar) {
        this.a = str;
        this.b = str2;
        this.c = gcbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fcb) {
                fcb fcbVar = (fcb) obj;
                if (this.a.equals(fcbVar.a) && this.b.equals(fcbVar.b) && this.c.equals(fcbVar.c)) {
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
