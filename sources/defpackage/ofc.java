package defpackage;

import java.util.Set;
public final class ofc implements nfc {
    public final Set a;
    public final cc0 b;
    public final rfc c;

    public ofc(Set set, cc0 cc0Var, rfc rfcVar) {
        this.a = set;
        this.b = cc0Var;
        this.c = rfcVar;
    }

    public final qfc a(String str, o64 o64Var, gdc gdcVar) {
        Set set = this.a;
        if (set.contains(o64Var)) {
            return new qfc(this.b, str, o64Var, gdcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", o64Var, set));
    }
}
