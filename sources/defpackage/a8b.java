package defpackage;

import j$.util.Objects;
public final class a8b {
    public final String a;
    public final String b;
    public final b8b c;

    public a8b(String str, String str2, b8b b8bVar) {
        this.a = str;
        this.b = str2;
        this.c = b8bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a8b) {
                a8b a8bVar = (a8b) obj;
                if (this.a.equals(a8bVar.a) && this.b.equals(a8bVar.b) && this.c.equals(a8bVar.c)) {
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
