package defpackage;
public final class j90 extends ks2 {
    public final eb0 a;

    public j90(eb0 eb0Var) {
        js2 js2Var = js2.a;
        this.a = eb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ks2) {
                if (this.a.equals(((j90) ((ks2) obj)).a)) {
                    Object obj2 = js2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ js2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + js2.a + "}";
    }
}
