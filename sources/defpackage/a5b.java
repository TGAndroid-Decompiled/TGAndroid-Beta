package defpackage;

import j$.util.Objects;
public final class a5b {
    public final String a;
    public final String b;
    public final b5b c;

    public a5b(String str, String str2, b5b b5bVar) {
        this.a = str;
        this.b = str2;
        this.c = b5bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a5b) {
                a5b a5bVar = (a5b) obj;
                if (this.a.equals(a5bVar.a) && this.b.equals(a5bVar.b) && this.c.equals(a5bVar.c)) {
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
