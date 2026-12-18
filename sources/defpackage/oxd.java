package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class oxd implements t4e {
    public transient nvd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            qxd qxdVar = (qxd) this;
            e3 e3Var2 = new e3(qxdVar, qxdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        nvd nvdVar = this.a;
        if (nvdVar == null) {
            qxd qxdVar = (qxd) this;
            nvd nvdVar2 = new nvd(qxdVar, qxdVar.c);
            this.a = nvdVar2;
            return nvdVar2;
        }
        return nvdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t4e)) {
            return false;
        }
        return a().equals(((oxd) ((t4e) obj)).a());
    }

    public final int hashCode() {
        return ((bt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((bt2) ((e3) a()).d).toString();
    }
}
