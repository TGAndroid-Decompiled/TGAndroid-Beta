package defpackage;

import java.util.Set;
public final class mdc implements ldc {
    public final Set a;
    public final bc0 b;
    public final pdc c;

    public mdc(Set set, bc0 bc0Var, pdc pdcVar) {
        this.a = set;
        this.b = bc0Var;
        this.c = pdcVar;
    }

    public final ndc a(String str, x54 x54Var, ebc ebcVar) {
        Set set = this.a;
        if (set.contains(x54Var)) {
            return new ndc(this.b, str, x54Var, ebcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", x54Var, set));
    }
}
