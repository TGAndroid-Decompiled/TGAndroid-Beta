package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class gxf implements btd {
    public transient pff a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            nxf nxfVar = (nxf) this;
            e3 e3Var2 = new e3(nxfVar, nxfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        pff pffVar = this.a;
        if (pffVar == null) {
            nxf nxfVar = (nxf) this;
            pff pffVar2 = new pff(nxfVar, nxfVar.c);
            this.a = pffVar2;
            return pffVar2;
        }
        return pffVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof btd)) {
            return false;
        }
        return a().equals(((gxf) ((btd) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
