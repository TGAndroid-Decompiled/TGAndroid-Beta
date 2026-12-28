package defpackage;
public final class ca0 extends xr2 {
    public final xb0 a;

    public ca0(xb0 xb0Var) {
        wr2 wr2Var = wr2.a;
        this.a = xb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof xr2) {
                if (this.a.equals(((ca0) ((xr2) obj)).a)) {
                    Object obj2 = wr2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ wr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + wr2.a + "}";
    }
}
