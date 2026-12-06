package defpackage;
public final class c90 extends bl2 {
    public final z80 a;

    public c90(z80 z80Var) {
        this.a = z80Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bl2) {
                bl2 bl2Var = (bl2) obj;
                Object obj2 = al2.a;
                if (obj2.equals(obj2)) {
                    if (this.a.equals(((c90) bl2Var).a)) {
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
        return ((al2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + al2.a + ", androidClientInfo=" + this.a + "}";
    }
}
