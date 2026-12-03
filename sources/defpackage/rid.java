package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class rid implements bqd {
    public transient ngd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            tid tidVar = (tid) this;
            e3 e3Var2 = new e3(tidVar, tidVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ngd ngdVar = this.a;
        if (ngdVar == null) {
            tid tidVar = (tid) this;
            ngd ngdVar2 = new ngd(tidVar, tidVar.c);
            this.a = ngdVar2;
            return ngdVar2;
        }
        return ngdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqd)) {
            return false;
        }
        return a().equals(((rid) ((bqd) obj)).a());
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
