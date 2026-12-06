package defpackage;
public final class b6a {
    public final e6a a;
    public final e6a b;

    public b6a(e6a e6aVar, e6a e6aVar2) {
        this.a = e6aVar;
        this.b = e6aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && b6a.class == obj.getClass()) {
                b6a b6aVar = (b6a) obj;
                if (this.a.equals(b6aVar.a) && this.b.equals(b6aVar.b)) {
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
        e6a e6aVar = this.a;
        sb.append(e6aVar);
        e6a e6aVar2 = this.b;
        if (e6aVar.equals(e6aVar2)) {
            str = "";
        } else {
            str = ", " + e6aVar2;
        }
        return f10.k(sb, str, "]");
    }
}
