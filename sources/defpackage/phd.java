package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class phd implements yod {
    public transient lfd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            rhd rhdVar = (rhd) this;
            e3 e3Var2 = new e3(rhdVar, rhdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        lfd lfdVar = this.a;
        if (lfdVar == null) {
            rhd rhdVar = (rhd) this;
            lfd lfdVar2 = new lfd(rhdVar, rhdVar.c);
            this.a = lfdVar2;
            return lfdVar2;
        }
        return lfdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yod)) {
            return false;
        }
        return a().equals(((phd) ((yod) obj)).a());
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
