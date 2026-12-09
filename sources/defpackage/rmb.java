package defpackage;

import java.util.Arrays;
public final class rmb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public rmb(s10 s10Var) {
        this.a = s10Var.a;
        this.b = s10Var.b;
        this.c = s10Var.c;
    }

    public final jqf a() {
        ao2 ao2Var = new ao2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        ao2Var.b = bool;
        ao2Var.c = Boolean.valueOf(this.a);
        ao2Var.d = Boolean.valueOf(this.b);
        ao2Var.e = bool;
        ao2Var.f = Boolean.valueOf(this.c);
        return new jqf(ao2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rmb) {
                rmb rmbVar = (rmb) obj;
                if (this.a == rmbVar.a && this.b == rmbVar.b && this.c == rmbVar.c && m4f.a(null, null)) {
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
