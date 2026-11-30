package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class pgd implements xnd {
    public transient led a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            rgd rgdVar = (rgd) this;
            e3 e3Var2 = new e3(rgdVar, rgdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        led ledVar = this.a;
        if (ledVar == null) {
            rgd rgdVar = (rgd) this;
            led ledVar2 = new led(rgdVar, rgdVar.c);
            this.a = ledVar2;
            return ledVar2;
        }
        return ledVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xnd)) {
            return false;
        }
        return a().equals(((pgd) ((xnd) obj)).a());
    }

    public final int hashCode() {
        return ((vp2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((vp2) ((e3) a()).d).toString();
    }
}
