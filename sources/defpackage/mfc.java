package defpackage;

import java.util.Set;
public final class mfc implements lfc {
    public final Set a;
    public final cc0 b;
    public final pfc c;

    public mfc(Set set, cc0 cc0Var, pfc pfcVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = pfcVar;
    }

    public final ofc a(String str, n64 n64Var, edc edcVar) {
        Set set = this.a;
        if (set.contains(n64Var)) {
            return new ofc(this.b, str, n64Var, edcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", n64Var, set));
    }
}
