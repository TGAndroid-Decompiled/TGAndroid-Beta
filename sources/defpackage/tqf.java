package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class tqf implements nmd {
    public transient d9f a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            arf arfVar = (arf) this;
            e3 e3Var2 = new e3(arfVar, arfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        d9f d9fVar = this.a;
        if (d9fVar == null) {
            arf arfVar = (arf) this;
            d9f d9fVar2 = new d9f(arfVar, arfVar.c);
            this.a = d9fVar2;
            return d9fVar2;
        }
        return d9fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nmd)) {
            return false;
        }
        return a().equals(((tqf) ((nmd) obj)).a());
    }

    public final int hashCode() {
        return ((vp2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((vp2) ((e3) a()).d).toString();
    }
}
