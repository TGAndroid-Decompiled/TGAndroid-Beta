package defpackage;

import java.util.Set;
public final class sdc implements rdc {
    public final Set a;
    public final bc0 b;
    public final udc c;

    public sdc(Set set, bc0 bc0Var, udc udcVar) {
        this.a = set;
        this.b = bc0Var;
        this.c = udcVar;
    }

    public final tdc a(String str, z54 z54Var, kbc kbcVar) {
        Set set = this.a;
        if (set.contains(z54Var)) {
            return new tdc(this.b, str, z54Var, kbcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", z54Var, set));
    }
}
