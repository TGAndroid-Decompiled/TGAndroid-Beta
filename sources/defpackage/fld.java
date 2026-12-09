package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class fld implements osd {
    public transient bjd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            hld hldVar = (hld) this;
            e3 e3Var2 = new e3(hldVar, hldVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        bjd bjdVar = this.a;
        if (bjdVar == null) {
            hld hldVar = (hld) this;
            bjd bjdVar2 = new bjd(hldVar, hldVar.c);
            this.a = bjdVar2;
            return bjdVar2;
        }
        return bjdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof osd)) {
            return false;
        }
        return a().equals(((fld) ((osd) obj)).a());
    }

    public final int hashCode() {
        return ((lr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((lr2) ((e3) a()).d).toString();
    }
}
