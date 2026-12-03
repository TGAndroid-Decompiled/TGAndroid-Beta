package defpackage;

import java.util.Set;
public final class dbc implements cbc {
    public final Set a;
    public final qb0 b;
    public final fbc c;

    public dbc(Set set, qb0 qb0Var, fbc fbcVar) {
        this.a = set;
        this.b = qb0Var;
        this.c = fbcVar;
    }

    public final ebc a(String str, q54 q54Var, v8c v8cVar) {
        Set set = this.a;
        if (set.contains(q54Var)) {
            return new ebc(this.b, str, q54Var, v8cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", q54Var, set));
    }
}
