package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class cvf implements xqd {
    public transient ldf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            jvf jvfVar = (jvf) this;
            e3 e3Var2 = new e3(jvfVar, jvfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ldf ldfVar = this.a;
        if (ldfVar == null) {
            jvf jvfVar = (jvf) this;
            ldf ldfVar2 = new ldf(jvfVar, jvfVar.c);
            this.a = ldfVar2;
            return ldfVar2;
        }
        return ldfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xqd)) {
            return false;
        }
        return a().equals(((cvf) ((xqd) obj)).a());
    }

    public final int hashCode() {
        return ((kr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((kr2) ((e3) a()).d).toString();
    }
}
