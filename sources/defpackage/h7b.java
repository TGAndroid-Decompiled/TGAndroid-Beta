package defpackage;

import j$.util.Objects;
public final class h7b {
    public final String a;
    public final String b;
    public final i7b c;

    public h7b(String str, String str2, i7b i7bVar) {
        this.a = str;
        this.b = str2;
        this.c = i7bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h7b) {
                h7b h7bVar = (h7b) obj;
                if (this.a.equals(h7bVar.a) && this.b.equals(h7bVar.b) && this.c.equals(h7bVar.c)) {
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
