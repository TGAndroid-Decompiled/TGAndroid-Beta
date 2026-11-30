package defpackage;

import j$.util.Objects;
public final class v4b {
    public final String a;
    public final String b;
    public final w4b c;

    public v4b(String str, String str2, w4b w4bVar) {
        this.a = str;
        this.b = str2;
        this.c = w4bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof v4b) {
                v4b v4bVar = (v4b) obj;
                if (this.a.equals(v4bVar.a) && this.b.equals(v4bVar.b) && this.c.equals(v4bVar.c)) {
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
