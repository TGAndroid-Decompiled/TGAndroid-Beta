package defpackage;

import java.util.Arrays;
public final class iob {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public iob(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final gsf a() {
        mo2 mo2Var = new mo2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        mo2Var.b = bool;
        mo2Var.c = Boolean.valueOf(this.a);
        mo2Var.d = Boolean.valueOf(this.b);
        mo2Var.e = bool;
        mo2Var.f = Boolean.valueOf(this.c);
        return new gsf(mo2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof iob) {
                iob iobVar = (iob) obj;
                if (this.a == iobVar.a && this.b == iobVar.b && this.c == iobVar.c && j6f.a(null, null)) {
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
