package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class luf implements hqd {
    public transient ucf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            suf sufVar = (suf) this;
            e3 e3Var2 = new e3(sufVar, sufVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ucf ucfVar = this.a;
        if (ucfVar == null) {
            suf sufVar = (suf) this;
            ucf ucfVar2 = new ucf(sufVar, sufVar.c);
            this.a = ucfVar2;
            return ucfVar2;
        }
        return ucfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hqd)) {
            return false;
        }
        return a().equals(((luf) ((hqd) obj)).a());
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
