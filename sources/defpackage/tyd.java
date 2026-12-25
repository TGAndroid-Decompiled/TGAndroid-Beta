package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class tyd implements z5e {
    public transient swd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            vyd vydVar = (vyd) this;
            e3 e3Var2 = new e3(vydVar, vydVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        swd swdVar = this.a;
        if (swdVar == null) {
            vyd vydVar = (vyd) this;
            swd swdVar2 = new swd(vydVar, vydVar.c);
            this.a = swdVar2;
            return swdVar2;
        }
        return swdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z5e)) {
            return false;
        }
        return a().equals(((tyd) ((z5e) obj)).a());
    }

    public final int hashCode() {
        return ((cu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cu2) ((e3) a()).d).toString();
    }
}
