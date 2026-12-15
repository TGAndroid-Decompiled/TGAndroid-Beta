package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class ixf implements dtd {
    public transient rff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            pxf pxfVar = (pxf) this;
            e3 e3Var2 = new e3(pxfVar, pxfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        rff rffVar = this.a;
        if (rffVar == null) {
            pxf pxfVar = (pxf) this;
            rff rffVar2 = new rff(pxfVar, pxfVar.c);
            this.a = rffVar2;
            return rffVar2;
        }
        return rffVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dtd)) {
            return false;
        }
        return a().equals(((ixf) ((dtd) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
