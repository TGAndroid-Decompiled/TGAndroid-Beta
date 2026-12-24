package defpackage;
public final class ua0 extends uu2 {
    public final pc0 a;

    public ua0(pc0 pc0Var) {
        tu2 tu2Var = tu2.a;
        this.a = pc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof uu2) {
                if (this.a.equals(((ua0) ((uu2) obj)).a)) {
                    Object obj2 = tu2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ tu2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + tu2.a + "}";
    }
}
