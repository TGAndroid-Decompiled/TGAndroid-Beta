package defpackage;

import java.util.Set;
public final class iac implements hac {
    public final Set a;
    public final db0 b;
    public final kac c;

    public iac(Set set, db0 db0Var, kac kacVar) {
        this.a = set;
        this.b = db0Var;
        this.c = kacVar;
    }

    public final jac a(String str, w44 w44Var, b8c b8cVar) {
        Set set = this.a;
        if (set.contains(w44Var)) {
            return new jac(this.b, str, w44Var, b8cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", w44Var, set));
    }
}
