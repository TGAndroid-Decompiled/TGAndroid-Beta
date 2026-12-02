package defpackage;

import java.util.Set;
public final class ebc implements dbc {
    public final Set a;
    public final qb0 b;
    public final gbc c;

    public ebc(Set set, qb0 qb0Var, gbc gbcVar) {
        this.a = set;
        this.b = qb0Var;
        this.c = gbcVar;
    }

    public final fbc a(String str, q54 q54Var, w8c w8cVar) {
        Set set = this.a;
        if (set.contains(q54Var)) {
            return new fbc(this.b, str, q54Var, w8cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", q54Var, set));
    }
}
