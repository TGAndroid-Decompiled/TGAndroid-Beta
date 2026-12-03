package defpackage;

import java.util.Arrays;
public final class akb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public akb(i10 i10Var) {
        this.a = i10Var.a;
        this.b = i10Var.b;
        this.c = i10Var.c;
    }

    public final vnf a() {
        sn2 sn2Var = new sn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        sn2Var.b = bool;
        sn2Var.c = Boolean.valueOf(this.a);
        sn2Var.d = Boolean.valueOf(this.b);
        sn2Var.e = bool;
        sn2Var.f = Boolean.valueOf(this.c);
        return new vnf(sn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof akb) {
                akb akbVar = (akb) obj;
                if (this.a == akbVar.a && this.b == akbVar.b && this.c == akbVar.c && p1f.a(null, null)) {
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
