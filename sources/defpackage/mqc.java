package defpackage;

import java.util.Set;
public final class mqc implements lqc {
    public final Set a;
    public final nd0 b;
    public final oqc c;

    public mqc(Set set, nd0 nd0Var, oqc oqcVar) {
        this.a = set;
        this.b = nd0Var;
        this.c = oqcVar;
    }

    public final nqc a(String str, ra4 ra4Var, xnc xncVar) {
        Set set = this.a;
        if (set.contains(ra4Var)) {
            return new nqc(this.b, str, ra4Var, xncVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", ra4Var, set));
    }
}
