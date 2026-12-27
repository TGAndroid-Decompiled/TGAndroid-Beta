package defpackage;

import java.util.ArrayList;
public final class oc0 {
    public final String a;
    public final ArrayList b;

    public oc0(String str, ArrayList arrayList) {
        if (str != null) {
            this.a = str;
            this.b = arrayList;
            return;
        }
        yaf.i("Null userAgent");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof oc0) {
                oc0 oc0Var = (oc0) obj;
                if (this.a.equals(oc0Var.a) && this.b.equals(oc0Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.a + ", usedDates=" + this.b + "}";
    }
}
