package defpackage;

import java.util.Set;
public final class fac implements eac {
    public final Set a;
    public final db0 b;
    public final hac c;

    public fac(Set set, db0 db0Var, hac hacVar) {
        this.a = set;
        this.b = db0Var;
        this.c = hacVar;
    }

    public final gac a(String str, v44 v44Var, y7c y7cVar) {
        Set set = this.a;
        if (set.contains(v44Var)) {
            return new gac(this.b, str, v44Var, y7cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", v44Var, set));
    }
}
