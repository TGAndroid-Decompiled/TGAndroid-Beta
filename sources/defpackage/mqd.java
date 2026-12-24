package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class mqd implements wxd {
    public transient iod a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            oqd oqdVar = (oqd) this;
            e3 e3Var2 = new e3(oqdVar, oqdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        iod iodVar = this.a;
        if (iodVar == null) {
            oqd oqdVar = (oqd) this;
            iod iodVar2 = new iod(oqdVar, oqdVar.c);
            this.a = iodVar2;
            return iodVar2;
        }
        return iodVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wxd)) {
            return false;
        }
        return a().equals(((mqd) ((wxd) obj)).a());
    }

    public final int hashCode() {
        return ((ur2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ur2) ((e3) a()).d).toString();
    }
}
