package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class tui implements wqg {
    public transient fdi a;
    public transient f3 b;

    public final Map a() {
        f3 f3Var = this.b;
        if (f3Var == null) {
            avi aviVar = (avi) this;
            f3 f3Var2 = new f3(aviVar, aviVar.c, (byte) 1);
            this.b = f3Var2;
            return f3Var2;
        }
        return f3Var;
    }

    public final Set b() {
        fdi fdiVar = this.a;
        if (fdiVar == null) {
            avi aviVar = (avi) this;
            fdi fdiVar2 = new fdi(aviVar, aviVar.c);
            this.a = fdiVar2;
            return fdiVar2;
        }
        return fdiVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wqg)) {
            return false;
        }
        return a().equals(((tui) ((wqg) obj)).a());
    }

    public final int hashCode() {
        return ((sp2) ((f3) a()).d).hashCode();
    }

    public final String toString() {
        return ((sp2) ((f3) a()).d).toString();
    }
}
