package defpackage;

import j$.util.Objects;
public final class hab {
    public final String a;
    public final String b;
    public final iab c;

    public hab(String str, String str2, iab iabVar) {
        this.a = str;
        this.b = str2;
        this.c = iabVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hab) {
                hab habVar = (hab) obj;
                if (this.a.equals(habVar.a) && this.b.equals(habVar.b) && this.c.equals(habVar.c)) {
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
