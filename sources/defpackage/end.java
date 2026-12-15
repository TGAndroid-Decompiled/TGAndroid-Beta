package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class end implements nud {
    public transient ald a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            gnd gndVar = (gnd) this;
            e3 e3Var2 = new e3(gndVar, gndVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ald aldVar = this.a;
        if (aldVar == null) {
            gnd gndVar = (gnd) this;
            ald aldVar2 = new ald(gndVar, gndVar.c);
            this.a = aldVar2;
            return aldVar2;
        }
        return aldVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nud)) {
            return false;
        }
        return a().equals(((end) ((nud) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
