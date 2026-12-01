package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class vrf implements rnd {
    public transient faf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            csf csfVar = (csf) this;
            e3 e3Var2 = new e3(csfVar, csfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        faf fafVar = this.a;
        if (fafVar == null) {
            csf csfVar = (csf) this;
            faf fafVar2 = new faf(csfVar, csfVar.c);
            this.a = fafVar2;
            return fafVar2;
        }
        return fafVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rnd)) {
            return false;
        }
        return a().equals(((vrf) ((rnd) obj)).a());
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
