package defpackage;

import java.util.Arrays;
public final class goh {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public goh(jq2 jq2Var) {
        this.a = (Boolean) jq2Var.b;
        this.b = (Boolean) jq2Var.c;
        this.c = (Boolean) jq2Var.d;
        this.d = (Boolean) jq2Var.e;
        this.e = (Boolean) jq2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof goh)) {
            return false;
        }
        goh gohVar = (goh) obj;
        if (a3h.a(this.a, gohVar.a) && a3h.a(this.b, gohVar.b) && a3h.a(this.c, gohVar.c) && a3h.a(this.d, gohVar.d) && a3h.a(this.e, gohVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
