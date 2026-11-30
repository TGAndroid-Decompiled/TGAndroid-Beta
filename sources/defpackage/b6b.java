package defpackage;

import j$.util.Objects;
public final class b6b {
    public final String a;
    public final String b;
    public final c6b c;

    public b6b(String str, String str2, c6b c6bVar) {
        this.a = str;
        this.b = str2;
        this.c = c6bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b6b) {
                b6b b6bVar = (b6b) obj;
                if (this.a.equals(b6bVar.a) && this.b.equals(b6bVar.b) && this.c.equals(b6bVar.c)) {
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
