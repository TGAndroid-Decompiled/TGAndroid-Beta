package defpackage;
public final class u90 extends rt2 {
    public final pb0 a;

    public u90(pb0 pb0Var) {
        qt2 qt2Var = qt2.a;
        this.a = pb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rt2) {
                if (this.a.equals(((u90) ((rt2) obj)).a)) {
                    Object obj2 = qt2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ qt2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + qt2.a + "}";
    }
}
