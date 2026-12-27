package defpackage;
public final class ra0 extends pn2 {
    public final oa0 a;

    public ra0(oa0 oa0Var) {
        this.a = oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof pn2) {
                pn2 pn2Var = (pn2) obj;
                Object obj2 = on2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((ra0) pn2Var).a)) {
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
        return ((on2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + on2.a + ", androidClientInfo=" + this.a + "}";
    }
}
