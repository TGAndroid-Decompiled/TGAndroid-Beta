package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class jfd implements rmd {
    public transient fdd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            lfd lfdVar = (lfd) this;
            e3 e3Var2 = new e3(lfdVar, lfdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        fdd fddVar = this.a;
        if (fddVar == null) {
            lfd lfdVar = (lfd) this;
            fdd fddVar2 = new fdd(lfdVar, lfdVar.c);
            this.a = fddVar2;
            return fddVar2;
        }
        return fddVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rmd)) {
            return false;
        }
        return a().equals(((jfd) ((rmd) obj)).a());
    }

    public final int hashCode() {
        return ((rq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((rq2) ((e3) a()).d).toString();
    }
}
