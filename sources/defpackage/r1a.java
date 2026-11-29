package defpackage;
public final class r1a {
    public final u1a a;
    public final u1a b;

    public r1a(u1a u1aVar, u1a u1aVar2) {
        this.a = u1aVar;
        this.b = u1aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && r1a.class == obj.getClass()) {
                r1a r1aVar = (r1a) obj;
                if (this.a.equals(r1aVar.a) && this.b.equals(r1aVar.b)) {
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
        u1a u1aVar = this.a;
        sb.append(u1aVar);
        u1a u1aVar2 = this.b;
        if (u1aVar.equals(u1aVar2)) {
            str = "";
        } else {
            str = ", " + u1aVar2;
        }
        return b10.k(sb, str, "]");
    }
}
