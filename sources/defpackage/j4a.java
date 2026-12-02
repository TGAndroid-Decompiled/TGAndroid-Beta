package defpackage;
public final class j4a {
    public final m4a a;
    public final m4a b;

    public j4a(m4a m4aVar, m4a m4aVar2) {
        this.a = m4aVar;
        this.b = m4aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j4a.class == obj.getClass()) {
                j4a j4aVar = (j4a) obj;
                if (this.a.equals(j4aVar.a) && this.b.equals(j4aVar.b)) {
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
        m4a m4aVar = this.a;
        sb.append(m4aVar);
        m4a m4aVar2 = this.b;
        if (m4aVar.equals(m4aVar2)) {
            str = "";
        } else {
            str = ", " + m4aVar2;
        }
        return z00.k(sb, str, "]");
    }
}
