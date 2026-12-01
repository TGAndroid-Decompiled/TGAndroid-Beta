package defpackage;

import j$.util.Objects;
public final class g7b {
    public final String a;
    public final String b;
    public final h7b c;

    public g7b(String str, String str2, h7b h7bVar) {
        this.a = str;
        this.b = str2;
        this.c = h7bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g7b) {
                g7b g7bVar = (g7b) obj;
                if (this.a.equals(g7bVar.a) && this.b.equals(g7bVar.b) && this.c.equals(g7bVar.c)) {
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
