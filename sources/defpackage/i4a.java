package defpackage;
public final class i4a {
    public final l4a a;
    public final l4a b;

    public i4a(l4a l4aVar, l4a l4aVar2) {
        this.a = l4aVar;
        this.b = l4aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i4a.class == obj.getClass()) {
                i4a i4aVar = (i4a) obj;
                if (this.a.equals(i4aVar.a) && this.b.equals(i4aVar.b)) {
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
        l4a l4aVar = this.a;
        sb.append(l4aVar);
        l4a l4aVar2 = this.b;
        if (l4aVar.equals(l4aVar2)) {
            str = "";
        } else {
            str = ", " + l4aVar2;
        }
        return z00.k(sb, str, "]");
    }
}
