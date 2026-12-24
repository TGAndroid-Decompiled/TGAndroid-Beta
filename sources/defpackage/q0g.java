package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class q0g implements mwd {
    public transient zif a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            x0g x0gVar = (x0g) this;
            e3 e3Var2 = new e3(x0gVar, x0gVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        zif zifVar = this.a;
        if (zifVar == null) {
            x0g x0gVar = (x0g) this;
            zif zifVar2 = new zif(x0gVar, x0gVar.c);
            this.a = zifVar2;
            return zifVar2;
        }
        return zifVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mwd)) {
            return false;
        }
        return a().equals(((q0g) ((mwd) obj)).a());
    }

    public final int hashCode() {
        return ((ur2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((ur2) ((e3) a()).d).toString();
    }
}
