package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class mkd implements wrd {
    public transient iid a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            okd okdVar = (okd) this;
            e3 e3Var2 = new e3(okdVar, okdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        iid iidVar = this.a;
        if (iidVar == null) {
            okd okdVar = (okd) this;
            iid iidVar2 = new iid(okdVar, okdVar.c);
            this.a = iidVar2;
            return iidVar2;
        }
        return iidVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wrd)) {
            return false;
        }
        return a().equals(((mkd) ((wrd) obj)).a());
    }

    public final int hashCode() {
        return ((gr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((gr2) ((e3) a()).d).toString();
    }
}
