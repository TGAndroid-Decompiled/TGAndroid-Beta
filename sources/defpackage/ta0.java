package defpackage;
public final class ta0 extends vn2 {
    public final qa0 a;

    public ta0(qa0 qa0Var) {
        this.a = qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof vn2) {
                vn2 vn2Var = (vn2) obj;
                Object obj2 = un2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((ta0) vn2Var).a)) {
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
        return ((un2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + un2.a + ", androidClientInfo=" + this.a + "}";
    }
}
