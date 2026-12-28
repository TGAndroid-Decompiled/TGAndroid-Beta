package defpackage;
public final class e7a {
    public final h7a a;
    public final h7a b;

    public e7a(h7a h7aVar, h7a h7aVar2) {
        this.a = h7aVar;
        this.b = h7aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && e7a.class == obj.getClass()) {
                e7a e7aVar = (e7a) obj;
                if (this.a.equals(e7aVar.a) && this.b.equals(e7aVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        h7a h7aVar = this.a;
        sb.append(h7aVar);
        h7a h7aVar2 = this.b;
        if (h7aVar.equals(h7aVar2)) {
            str = "";
        } else {
            str = ", " + h7aVar2;
        }
        return h50.k(sb, str, "]");
    }
}
