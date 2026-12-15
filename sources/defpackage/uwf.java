package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class uwf implements psd {
    public transient dff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            bxf bxfVar = (bxf) this;
            e3 e3Var2 = new e3(bxfVar, bxfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        dff dffVar = this.a;
        if (dffVar == null) {
            bxf bxfVar = (bxf) this;
            dff dffVar2 = new dff(bxfVar, bxfVar.c);
            this.a = dffVar2;
            return dffVar2;
        }
        return dffVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof psd)) {
            return false;
        }
        return a().equals(((uwf) ((psd) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
