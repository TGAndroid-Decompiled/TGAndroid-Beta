package defpackage;

import java.util.Arrays;
public final class akb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public akb(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
    }

    public final wnf a() {
        rn2 rn2Var = new rn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        rn2Var.b = bool;
        rn2Var.c = Boolean.valueOf(this.a);
        rn2Var.d = Boolean.valueOf(this.b);
        rn2Var.e = bool;
        rn2Var.f = Boolean.valueOf(this.c);
        return new wnf(rn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof akb) {
                akb akbVar = (akb) obj;
                if (this.a == akbVar.a && this.b == akbVar.b && this.c == akbVar.c && q1f.a(null, null)) {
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
