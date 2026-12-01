package defpackage;

import java.util.Arrays;
public final class gjb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public gjb(u00 u00Var) {
        this.a = u00Var.a;
        this.b = u00Var.b;
        this.c = u00Var.c;
    }

    public final vmf a() {
        dn2 dn2Var = new dn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        dn2Var.b = bool;
        dn2Var.c = Boolean.valueOf(this.a);
        dn2Var.d = Boolean.valueOf(this.b);
        dn2Var.e = bool;
        dn2Var.f = Boolean.valueOf(this.c);
        return new vmf(dn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof gjb) {
                gjb gjbVar = (gjb) obj;
                if (this.a == gjbVar.a && this.b == gjbVar.b && this.c == gjbVar.c && r0f.a(null, null)) {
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
