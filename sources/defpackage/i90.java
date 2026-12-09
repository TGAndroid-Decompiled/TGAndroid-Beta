package defpackage;
public final class i90 extends bs2 {
    public final db0 a;

    public i90(db0 db0Var) {
        as2 as2Var = as2.a;
        this.a = db0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bs2) {
                if (this.a.equals(((i90) ((bs2) obj)).a)) {
                    Object obj2 = as2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ as2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + as2.a + "}";
    }
}
