package defpackage;
public final class ua0 extends su2 {
    public final pc0 a;

    public ua0(pc0 pc0Var) {
        ru2 ru2Var = ru2.a;
        this.a = pc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof su2) {
                if (this.a.equals(((ua0) ((su2) obj)).a)) {
                    Object obj2 = ru2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ru2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + ru2.a + "}";
    }
}
