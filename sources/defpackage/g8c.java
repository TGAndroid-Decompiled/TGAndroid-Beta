package defpackage;

import java.util.Set;
public final class g8c implements f8c {
    public final Set a;
    public final tb0 b;
    public final i8c c;

    public g8c(Set set, tb0 tb0Var, i8c i8cVar) {
        this.a = set;
        this.b = tb0Var;
        this.c = i8cVar;
    }

    public final h8c a(String str, s44 s44Var, z5c z5cVar) {
        Set set = this.a;
        if (set.contains(s44Var)) {
            return new h8c(this.b, str, s44Var, z5cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", s44Var, set));
    }
}
