package defpackage;
public final class t3a {
    public final w3a a;
    public final w3a b;

    public t3a(w3a w3aVar, w3a w3aVar2) {
        this.a = w3aVar;
        this.b = w3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t3a.class == obj.getClass()) {
                t3a t3aVar = (t3a) obj;
                if (this.a.equals(t3aVar.a) && this.b.equals(t3aVar.b)) {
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
        w3a w3aVar = this.a;
        sb.append(w3aVar);
        w3a w3aVar2 = this.b;
        if (w3aVar.equals(w3aVar2)) {
            str = "";
        } else {
            str = ", " + w3aVar2;
        }
        return m00.k(sb, str, "]");
    }
}
