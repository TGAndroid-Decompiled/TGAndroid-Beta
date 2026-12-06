package defpackage;

import java.util.Arrays;
public final class vlb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public vlb(n10 n10Var) {
        this.a = n10Var.a;
        this.b = n10Var.b;
        this.c = n10Var.c;
    }

    public final qpf a() {
        vn2 vn2Var = new vn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        vn2Var.b = bool;
        vn2Var.c = Boolean.valueOf(this.a);
        vn2Var.d = Boolean.valueOf(this.b);
        vn2Var.e = bool;
        vn2Var.f = Boolean.valueOf(this.c);
        return new qpf(vn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof vlb) {
                vlb vlbVar = (vlb) obj;
                if (this.a == vlbVar.a && this.b == vlbVar.b && this.c == vlbVar.c && o3f.a(null, null)) {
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
