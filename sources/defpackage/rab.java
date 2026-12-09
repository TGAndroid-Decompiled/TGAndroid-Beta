package defpackage;

import j$.util.Objects;
public final class rab {
    public final String a;
    public final String b;
    public final sab c;

    public rab(String str, String str2, sab sabVar) {
        this.a = str;
        this.b = str2;
        this.c = sabVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rab) {
                rab rabVar = (rab) obj;
                if (this.a.equals(rabVar.a) && this.b.equals(rabVar.b) && this.c.equals(rabVar.c)) {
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
