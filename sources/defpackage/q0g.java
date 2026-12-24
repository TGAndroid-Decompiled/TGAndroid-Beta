package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class q0g implements mwd {
    public transient ajf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            x0g x0gVar = (x0g) this;
            e3 e3Var2 = new e3(x0gVar, x0gVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ajf ajfVar = this.a;
        if (ajfVar == null) {
            x0g x0gVar = (x0g) this;
            ajf ajfVar2 = new ajf(x0gVar, x0gVar.c);
            this.a = ajfVar2;
            return ajfVar2;
        }
        return ajfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mwd)) {
            return false;
        }
        return a().equals(((q0g) ((mwd) obj)).a());
    }

    public final int hashCode() {
        return ((ur2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ur2) ((e3) a()).d).toString();
    }
}
