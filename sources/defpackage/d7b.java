package defpackage;

import j$.util.Objects;
public final class d7b {
    public final String a;
    public final String b;
    public final e7b c;

    public d7b(String str, String str2, e7b e7bVar) {
        this.a = str;
        this.b = str2;
        this.c = e7bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d7b) {
                d7b d7bVar = (d7b) obj;
                if (this.a.equals(d7bVar.a) && this.b.equals(d7bVar.b) && this.c.equals(d7bVar.c)) {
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
