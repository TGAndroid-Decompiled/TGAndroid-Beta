package defpackage;

import java.util.Arrays;
public final class ehb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public ehb(j10 j10Var) {
        this.a = j10Var.a;
        this.b = j10Var.b;
        this.c = j10Var.c;
    }

    public final nkf a() {
        hn2 hn2Var = new hn2((byte) 23, false);
        Boolean bool = Boolean.FALSE;
        hn2Var.b = bool;
        hn2Var.c = Boolean.valueOf(this.a);
        hn2Var.d = Boolean.valueOf(this.b);
        hn2Var.e = bool;
        hn2Var.f = Boolean.valueOf(this.c);
        return new nkf(hn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ehb) {
                ehb ehbVar = (ehb) obj;
                if (this.a == ehbVar.a && this.b == ehbVar.b && this.c == ehbVar.c && fye.a(null, null)) {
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
