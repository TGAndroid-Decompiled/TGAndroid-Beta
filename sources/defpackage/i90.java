package defpackage;
public final class i90 extends rl2 {
    public final f90 a;

    public i90(f90 f90Var) {
        this.a = f90Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rl2) {
                rl2 rl2Var = (rl2) obj;
                Object obj2 = ql2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((i90) rl2Var).a)) {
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
        return ((ql2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ql2.a + ", androidClientInfo=" + this.a + "}";
    }
}
