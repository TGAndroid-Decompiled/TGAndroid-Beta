package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class npf implements hld {
    public transient x7f a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            upf upfVar = (upf) this;
            e3 e3Var2 = new e3(upfVar, upfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        x7f x7fVar = this.a;
        if (x7fVar == null) {
            upf upfVar = (upf) this;
            x7f x7fVar2 = new x7f(upfVar, upfVar.c);
            this.a = x7fVar2;
            return x7fVar2;
        }
        return x7fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hld)) {
            return false;
        }
        return a().equals(((npf) ((hld) obj)).a());
    }

    public final int hashCode() {
        return ((rq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((rq2) ((e3) a()).d).toString();
    }
}
