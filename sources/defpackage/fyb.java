package defpackage;

import java.util.Arrays;
public final class fyb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public fyb(a30 a30Var) {
        this.a = a30Var.a;
        this.b = a30Var.b;
        this.c = a30Var.c;
    }

    public final goh a() {
        jq2 jq2Var = new jq2((byte) 24, false);
        Boolean bool = Boolean.FALSE;
        jq2Var.b = bool;
        jq2Var.c = Boolean.valueOf(this.a);
        jq2Var.d = Boolean.valueOf(this.b);
        jq2Var.e = bool;
        jq2Var.f = Boolean.valueOf(this.c);
        return new goh(jq2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof fyb) {
                fyb fybVar = (fyb) obj;
                if (this.a == fybVar.a && this.b == fybVar.b && this.c == fybVar.c && a3h.a(null, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
