package defpackage;

import java.util.Set;
public final class mcf implements lcf {
    public final Set a;
    public final qc0 b;
    public final ocf c;

    public mcf(Set set, qc0 qc0Var, ocf ocfVar) {
        this.a = set;
        this.b = qc0Var;
        this.c = ocfVar;
    }

    public final ncf a(String str, y44 y44Var, q9f q9fVar) {
        Set set = this.a;
        if (set.contains(y44Var)) {
            return new ncf(this.b, str, y44Var, q9fVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", y44Var, set));
    }
}
