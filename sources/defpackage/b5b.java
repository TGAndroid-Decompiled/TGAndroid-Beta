package defpackage;

import j$.util.Objects;
public final class b5b {
    public final String a;
    public final String b;
    public final c5b c;

    public b5b(String str, String str2, c5b c5bVar) {
        this.a = str;
        this.b = str2;
        this.c = c5bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b5b) {
                b5b b5bVar = (b5b) obj;
                if (this.a.equals(b5bVar.a) && this.b.equals(b5bVar.b) && this.c.equals(b5bVar.c)) {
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
