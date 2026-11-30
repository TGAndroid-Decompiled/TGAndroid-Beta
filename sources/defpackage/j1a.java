package defpackage;
public final class j1a {
    public final m1a a;
    public final m1a b;

    public j1a(m1a m1aVar, m1a m1aVar2) {
        this.a = m1aVar;
        this.b = m1aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && j1a.class == obj.getClass()) {
                j1a j1aVar = (j1a) obj;
                if (this.a.equals(j1aVar.a) && this.b.equals(j1aVar.b)) {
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
        m1a m1aVar = this.a;
        sb.append(m1aVar);
        m1a m1aVar2 = this.b;
        if (m1aVar.equals(m1aVar2)) {
            str = "";
        } else {
            str = ", " + m1aVar2;
        }
        return b00.k(sb, str, "]");
    }
}
