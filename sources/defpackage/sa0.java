package defpackage;
public final class sa0 extends mu2 {
    public final nc0 a;

    public sa0(nc0 nc0Var) {
        lu2 lu2Var = lu2.a;
        this.a = nc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mu2) {
                if (this.a.equals(((sa0) ((mu2) obj)).a)) {
                    Object obj2 = lu2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ lu2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + lu2.a + "}";
    }
}
