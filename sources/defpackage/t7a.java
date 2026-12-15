package defpackage;
public final class t7a {
    public final w7a a;
    public final w7a b;

    public t7a(w7a w7aVar, w7a w7aVar2) {
        this.a = w7aVar;
        this.b = w7aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t7a.class == obj.getClass()) {
                t7a t7aVar = (t7a) obj;
                if (this.a.equals(t7aVar.a) && this.b.equals(t7aVar.b)) {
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
        w7a w7aVar = this.a;
        sb.append(w7aVar);
        w7a w7aVar2 = this.b;
        if (w7aVar.equals(w7aVar2)) {
            str = "";
        } else {
            str = ", " + w7aVar2;
        }
        return o40.l(sb, str, "]");
    }
}
