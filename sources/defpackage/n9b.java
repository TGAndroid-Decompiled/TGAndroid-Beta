package defpackage;

import j$.util.Objects;
public final class n9b {
    public final String a;
    public final String b;
    public final o9b c;

    public n9b(String str, String str2, o9b o9bVar) {
        this.a = str;
        this.b = str2;
        this.c = o9bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n9b) {
                n9b n9bVar = (n9b) obj;
                if (this.a.equals(n9bVar.a) && this.b.equals(n9bVar.b) && this.c.equals(n9bVar.c)) {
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
