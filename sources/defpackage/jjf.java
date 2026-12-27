package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class jjf implements pqf {
    public transient ihf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            ljf ljfVar = (ljf) this;
            e3 e3Var2 = new e3(ljfVar, ljfVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ihf ihfVar = this.a;
        if (ihfVar == null) {
            ljf ljfVar = (ljf) this;
            ihf ihfVar2 = new ihf(ljfVar, ljfVar.c);
            this.a = ihfVar2;
            return ihfVar2;
        }
        return ihfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pqf)) {
            return false;
        }
        return a().equals(((jjf) ((pqf) obj)).a());
    }

    public final int hashCode() {
        return ((wt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wt2) ((e3) a()).d).toString();
    }
}
