package defpackage;
public final class ca0 extends yr2 {
    public final xb0 a;

    public ca0(xb0 xb0Var) {
        xr2 xr2Var = xr2.a;
        this.a = xb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof yr2) {
                if (this.a.equals(((ca0) ((yr2) obj)).a)) {
                    Object obj2 = xr2.a;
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
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ xr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + xr2.a + "}";
    }
}
