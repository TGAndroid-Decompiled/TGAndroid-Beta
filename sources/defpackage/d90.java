package defpackage;
public final class d90 extends wr2 {
    public final ya0 a;

    public d90(ya0 ya0Var) {
        vr2 vr2Var = vr2.a;
        this.a = ya0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof wr2) {
                if (this.a.equals(((d90) ((wr2) obj)).a)) {
                    Object obj2 = vr2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ vr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + vr2.a + "}";
    }
}
