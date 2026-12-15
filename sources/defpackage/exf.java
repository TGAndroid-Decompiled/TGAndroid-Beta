package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class exf implements zsd {
    public transient nff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            lxf lxfVar = (lxf) this;
            e3 e3Var2 = new e3(lxfVar, lxfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        nff nffVar = this.a;
        if (nffVar == null) {
            lxf lxfVar = (lxf) this;
            nff nffVar2 = new nff(lxfVar, lxfVar.c);
            this.a = nffVar2;
            return nffVar2;
        }
        return nffVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zsd)) {
            return false;
        }
        return a().equals(((exf) ((zsd) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
