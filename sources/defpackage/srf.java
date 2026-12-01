package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class srf implements ond {
    public transient caf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            zrf zrfVar = (zrf) this;
            e3 e3Var2 = new e3(zrfVar, zrfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        caf cafVar = this.a;
        if (cafVar == null) {
            zrf zrfVar = (zrf) this;
            caf cafVar2 = new caf(zrfVar, zrfVar.c);
            this.a = cafVar2;
            return cafVar2;
        }
        return cafVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ond)) {
            return false;
        }
        return a().equals(((srf) ((ond) obj)).a());
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
