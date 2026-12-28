package defpackage;

import java.util.Arrays;
public final class jmb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public jmb(l20 l20Var) {
        this.a = l20Var.a;
        this.b = l20Var.b;
        this.c = l20Var.c;
    }

    public final oei a() {
        un2 un2Var = new un2((byte) 26, false);
        Boolean bool = Boolean.FALSE;
        un2Var.b = bool;
        un2Var.c = Boolean.valueOf(this.a);
        un2Var.d = Boolean.valueOf(this.b);
        un2Var.e = bool;
        un2Var.f = Boolean.valueOf(this.c);
        return new oei(un2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof jmb) {
                jmb jmbVar = (jmb) obj;
                if (this.a == jmbVar.a && this.b == jmbVar.b && this.c == jmbVar.c && tth.a(null, null)) {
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
