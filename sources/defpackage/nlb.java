package defpackage;

import java.util.Arrays;
public final class nlb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public nlb(i10 i10Var) {
        this.a = i10Var.a;
        this.b = i10Var.b;
        this.c = i10Var.c;
    }

    public final kpf a() {
        rn2 rn2Var = new rn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        rn2Var.b = bool;
        rn2Var.c = Boolean.valueOf(this.a);
        rn2Var.d = Boolean.valueOf(this.b);
        rn2Var.e = bool;
        rn2Var.f = Boolean.valueOf(this.c);
        return new kpf(rn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof nlb) {
                nlb nlbVar = (nlb) obj;
                if (this.a == nlbVar.a && this.b == nlbVar.b && this.c == nlbVar.c && k3f.a(null, null)) {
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
