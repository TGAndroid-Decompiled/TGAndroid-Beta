package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class ini implements fjg {
    public transient r5i a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            pni pniVar = (pni) this;
            e3 e3Var2 = new e3(pniVar, pniVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        r5i r5iVar = this.a;
        if (r5iVar == null) {
            pni pniVar = (pni) this;
            r5i r5iVar2 = new r5i(pniVar, pniVar.c);
            this.a = r5iVar2;
            return r5iVar2;
        }
        return r5iVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fjg)) {
            return false;
        }
        return a().equals(((ini) ((fjg) obj)).a());
    }

    public final int hashCode() {
        return ((ir2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ir2) ((e3) a()).d).toString();
    }
}
