package defpackage;
public final class k80 extends er2 {
    public final fa0 a;

    public k80(fa0 fa0Var) {
        dr2 dr2Var = dr2.a;
        this.a = fa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof er2) {
                if (this.a.equals(((k80) ((er2) obj)).a)) {
                    Object obj2 = dr2.a;
                    if (obj2.equals(obj2)) {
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ dr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + dr2.a + "}";
    }
}
