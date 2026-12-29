package defpackage;
public final class ba0 extends al2 {
    public final y90 a;

    public ba0(y90 y90Var) {
        this.a = y90Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof al2) {
                al2 al2Var = (al2) obj;
                Object obj2 = zk2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((ba0) al2Var).a)) {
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
        return ((zk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + zk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
