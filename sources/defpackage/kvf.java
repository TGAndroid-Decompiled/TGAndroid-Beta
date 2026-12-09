package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class kvf implements erd {
    public transient tdf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            rvf rvfVar = (rvf) this;
            e3 e3Var2 = new e3(rvfVar, rvfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        tdf tdfVar = this.a;
        if (tdfVar == null) {
            rvf rvfVar = (rvf) this;
            tdf tdfVar2 = new tdf(rvfVar, rvfVar.c);
            this.a = tdfVar2;
            return tdfVar2;
        }
        return tdfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof erd)) {
            return false;
        }
        return a().equals(((kvf) ((erd) obj)).a());
    }

    public final int hashCode() {
        return ((lr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((lr2) ((e3) a()).d).toString();
    }
}
