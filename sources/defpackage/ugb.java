package defpackage;

import java.util.Arrays;
public final class ugb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public ugb(j00 j00Var) {
        this.a = j00Var.a;
        this.b = j00Var.b;
        this.c = j00Var.c;
    }

    public final bkf a() {
        jm2 jm2Var = new jm2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        jm2Var.b = bool;
        jm2Var.c = Boolean.valueOf(this.a);
        jm2Var.d = Boolean.valueOf(this.b);
        jm2Var.e = bool;
        jm2Var.f = Boolean.valueOf(this.c);
        return new bkf(jm2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ugb) {
                ugb ugbVar = (ugb) obj;
                if (this.a == ugbVar.a && this.b == ugbVar.b && this.c == ugbVar.c && txe.a(null, null)) {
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
