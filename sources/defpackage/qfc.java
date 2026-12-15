package defpackage;

import java.util.Set;
public final class qfc implements pfc {
    public final Set a;
    public final cc0 b;
    public final tfc c;

    public qfc(Set set, cc0 cc0Var, tfc tfcVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = tfcVar;
    }

    public final sfc a(String str, o64 o64Var, idc idcVar) {
        Set set = this.a;
        if (set.contains(o64Var)) {
            return new sfc(this.b, str, o64Var, idcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", o64Var, set));
    }
}
