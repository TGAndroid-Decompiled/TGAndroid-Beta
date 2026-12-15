package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class rmd implements ztd {
    public transient nkd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            tmd tmdVar = (tmd) this;
            e3 e3Var2 = new e3(tmdVar, tmdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        nkd nkdVar = this.a;
        if (nkdVar == null) {
            tmd tmdVar = (tmd) this;
            nkd nkdVar2 = new nkd(tmdVar, tmdVar.c);
            this.a = nkdVar2;
            return nkdVar2;
        }
        return nkdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ztd)) {
            return false;
        }
        return a().equals(((rmd) ((ztd) obj)).a());
    }

    public final int hashCode() {
        return ((wr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wr2) ((e3) a()).d).toString();
    }
}
