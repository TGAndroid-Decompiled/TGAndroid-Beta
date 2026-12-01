package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class thd implements cpd {
    public transient pfd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            vhd vhdVar = (vhd) this;
            e3 e3Var2 = new e3(vhdVar, vhdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        pfd pfdVar = this.a;
        if (pfdVar == null) {
            vhd vhdVar = (vhd) this;
            pfd pfdVar2 = new pfd(vhdVar, vhdVar.c);
            this.a = pfdVar2;
            return pfdVar2;
        }
        return pfdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cpd)) {
            return false;
        }
        return a().equals(((thd) ((cpd) obj)).a());
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
