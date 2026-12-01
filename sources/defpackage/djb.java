package defpackage;

import java.util.Arrays;
public final class djb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public djb(u00 u00Var) {
        this.a = u00Var.a;
        this.b = u00Var.b;
        this.c = u00Var.c;
    }

    public final smf a() {
        dn2 dn2Var = new dn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        dn2Var.b = bool;
        dn2Var.c = Boolean.valueOf(this.a);
        dn2Var.d = Boolean.valueOf(this.b);
        dn2Var.e = bool;
        dn2Var.f = Boolean.valueOf(this.c);
        return new smf(dn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof djb) {
                djb djbVar = (djb) obj;
                if (this.a == djbVar.a && this.b == djbVar.b && this.c == djbVar.c && o0f.a(null, null)) {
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
