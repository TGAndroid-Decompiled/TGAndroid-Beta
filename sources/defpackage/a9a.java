package defpackage;
public final class a9a {
    public final d9a a;
    public final d9a b;

    public a9a(d9a d9aVar, d9a d9aVar2) {
        this.a = d9aVar;
        this.b = d9aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a9a.class == obj.getClass()) {
                a9a a9aVar = (a9a) obj;
                if (this.a.equals(a9aVar.a) && this.b.equals(a9aVar.b)) {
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
        d9a d9aVar = this.a;
        sb.append(d9aVar);
        d9a d9aVar2 = this.b;
        if (d9aVar.equals(d9aVar2)) {
            str = "";
        } else {
            str = ", " + d9aVar2;
        }
        return h50.k(sb, str, "]");
    }
}
