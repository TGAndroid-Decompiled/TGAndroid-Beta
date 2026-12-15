package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class and implements jud {
    public transient wkd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            cnd cndVar = (cnd) this;
            e3 e3Var2 = new e3(cndVar, cndVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        wkd wkdVar = this.a;
        if (wkdVar == null) {
            cnd cndVar = (cnd) this;
            wkd wkdVar2 = new wkd(cndVar, cndVar.c);
            this.a = wkdVar2;
            return wkdVar2;
        }
        return wkdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jud)) {
            return false;
        }
        return a().equals(((and) ((jud) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
