package defpackage;
public final class t90 extends um2 {
    public final q90 a;

    public t90(q90 q90Var) {
        this.a = q90Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof um2) {
                um2 um2Var = (um2) obj;
                Object obj2 = tm2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((t90) um2Var).a)) {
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
        return ((tm2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + tm2.a + ", androidClientInfo=" + this.a + "}";
    }
}
