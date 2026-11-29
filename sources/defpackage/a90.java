package defpackage;
public final class a90 extends hr2 {
    public final va0 a;

    public a90(va0 va0Var) {
        gr2 gr2Var = gr2.a;
        this.a = va0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof hr2) {
                if (this.a.equals(((a90) ((hr2) obj)).a)) {
                    Object obj2 = gr2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ gr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + gr2.a + "}";
    }
}
