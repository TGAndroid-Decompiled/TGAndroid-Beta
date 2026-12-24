package defpackage;
public final class u9a {
    public final x9a a;
    public final x9a b;

    public u9a(x9a x9aVar, x9a x9aVar2) {
        this.a = x9aVar;
        this.b = x9aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && u9a.class == obj.getClass()) {
                u9a u9aVar = (u9a) obj;
                if (this.a.equals(u9aVar.a) && this.b.equals(u9aVar.b)) {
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
        x9a x9aVar = this.a;
        sb.append(x9aVar);
        x9a x9aVar2 = this.b;
        if (x9aVar.equals(x9aVar2)) {
            str = "";
        } else {
            str = ", " + x9aVar2;
        }
        return o40.l(sb, str, "]");
    }
}
