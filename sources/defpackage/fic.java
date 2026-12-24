package defpackage;

import java.util.Set;
public final class fic implements eic {
    public final Set a;
    public final cc0 b;
    public final iic c;

    public fic(Set set, cc0 cc0Var, iic iicVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = iicVar;
    }

    public final hic a(String str, m64 m64Var, xfc xfcVar) {
        Set set = this.a;
        if (set.contains(m64Var)) {
            return new hic(this.b, str, m64Var, xfcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", m64Var, set));
    }
}
