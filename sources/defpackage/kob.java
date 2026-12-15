package defpackage;

import java.util.Arrays;
public final class kob {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public kob(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final isf a() {
        mo2 mo2Var = new mo2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        mo2Var.b = bool;
        mo2Var.c = Boolean.valueOf(this.a);
        mo2Var.d = Boolean.valueOf(this.b);
        mo2Var.e = bool;
        mo2Var.f = Boolean.valueOf(this.c);
        return new isf(mo2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof kob) {
                kob kobVar = (kob) obj;
                if (this.a == kobVar.a && this.b == kobVar.b && this.c == kobVar.c && l6f.a(null, null)) {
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
