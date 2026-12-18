package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class o7g implements j3e {
    public transient xpf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            v7g v7gVar = (v7g) this;
            e3 e3Var2 = new e3(v7gVar, v7gVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        xpf xpfVar = this.a;
        if (xpfVar == null) {
            v7g v7gVar = (v7g) this;
            xpf xpfVar2 = new xpf(v7gVar, v7gVar.c);
            this.a = xpfVar2;
            return xpfVar2;
        }
        return xpfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j3e)) {
            return false;
        }
        return a().equals(((o7g) ((j3e) obj)).a());
    }

    public final int hashCode() {
        return ((bt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((bt2) ((e3) a()).d).toString();
    }
}
