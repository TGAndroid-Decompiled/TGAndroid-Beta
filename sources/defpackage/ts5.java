package defpackage;

import j$.util.Objects;
public final class ts5 {
    public final ew4 a;
    public final String b;
    public final String c;

    public ts5(ew4 ew4Var, String str, String str2) {
        dw4 a = ew4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ew4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ts5) {
                ts5 ts5Var = (ts5) obj;
                if (this.a.equals(ts5Var.a) && Objects.equals(this.b, ts5Var.b) && Objects.equals(this.c, ts5Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
