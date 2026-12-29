package defpackage;

import j$.util.Objects;
public final class acb {
    public final String a;
    public final String b;
    public final bcb c;

    public acb(String str, String str2, bcb bcbVar) {
        this.a = str;
        this.b = str2;
        this.c = bcbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof acb) {
                acb acbVar = (acb) obj;
                if (this.a.equals(acbVar.a) && this.b.equals(acbVar.b) && this.c.equals(acbVar.c)) {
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
