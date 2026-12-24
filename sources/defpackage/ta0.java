package defpackage;
public final class ta0 extends xn2 {
    public final qa0 a;

    public ta0(qa0 qa0Var) {
        this.a = qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xn2) {
                xn2 xn2Var = (xn2) obj;
                Object obj2 = wn2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((ta0) xn2Var).a)) {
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
        return ((wn2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + wn2.a + ", androidClientInfo=" + this.a + "}";
    }
}
