package defpackage;
public final class j90 extends ms2 {
    public final eb0 a;

    public j90(eb0 eb0Var) {
        ls2 ls2Var = ls2.a;
        this.a = eb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ms2) {
                if (this.a.equals(((j90) ((ms2) obj)).a)) {
                    Object obj2 = ls2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ls2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + ls2.a + "}";
    }
}
