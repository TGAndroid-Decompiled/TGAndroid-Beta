package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class vsf implements rod {
    public transient fbf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            ctf ctfVar = (ctf) this;
            e3 e3Var2 = new e3(ctfVar, ctfVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        fbf fbfVar = this.a;
        if (fbfVar == null) {
            ctf ctfVar = (ctf) this;
            fbf fbfVar2 = new fbf(ctfVar, ctfVar.c);
            this.a = fbfVar2;
            return fbfVar2;
        }
        return fbfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rod)) {
            return false;
        }
        return a().equals(((vsf) ((rod) obj)).a());
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
