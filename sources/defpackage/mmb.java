package defpackage;

import java.util.Arrays;
public final class mmb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public mmb(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final bqf a() {
        ao2 ao2Var = new ao2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        ao2Var.b = bool;
        ao2Var.c = Boolean.valueOf(this.a);
        ao2Var.d = Boolean.valueOf(this.b);
        ao2Var.e = bool;
        ao2Var.f = Boolean.valueOf(this.c);
        return new bqf(ao2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mmb) {
                mmb mmbVar = (mmb) obj;
                if (this.a == mmbVar.a && this.b == mmbVar.b && this.c == mmbVar.c && d4f.a(null, null)) {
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
