package defpackage;
public final class h90 extends fl2 {
    public final e90 a;

    public h90(e90 e90Var) {
        this.a = e90Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fl2) {
                fl2 fl2Var = (fl2) obj;
                Object obj2 = el2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((h90) fl2Var).a)) {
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
        return ((el2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + el2.a + ", androidClientInfo=" + this.a + "}";
    }
}
