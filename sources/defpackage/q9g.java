package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class q9g implements wgg {
    public transient o7g a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            s9g s9gVar = (s9g) this;
            e3 e3Var2 = new e3(s9gVar, s9gVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        o7g o7gVar = this.a;
        if (o7gVar == null) {
            s9g s9gVar = (s9g) this;
            o7g o7gVar2 = new o7g(s9gVar, s9gVar.c);
            this.a = o7gVar2;
            return o7gVar2;
        }
        return o7gVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wgg)) {
            return false;
        }
        return a().equals(((q9g) ((wgg) obj)).a());
    }

    public final int hashCode() {
        return ((hr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((hr2) ((e3) a()).d).toString();
    }
}
