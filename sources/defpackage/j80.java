package defpackage;
public final class j80 extends jk2 {
    public final g80 a;

    public j80(g80 g80Var) {
        this.a = g80Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jk2) {
                jk2 jk2Var = (jk2) obj;
                Object obj2 = ik2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((j80) jk2Var).a)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((ik2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ik2.a + ", androidClientInfo=" + this.a + "}";
    }
}
