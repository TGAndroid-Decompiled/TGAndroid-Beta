package defpackage;
public final class a80 extends kq2 {
    public final v90 a;

    public a80(v90 v90Var) {
        jq2 jq2Var = jq2.a;
        this.a = v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof kq2) {
                if (this.a.equals(((a80) ((kq2) obj)).a)) {
                    Object obj2 = jq2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ jq2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + jq2.a + "}";
    }
}
