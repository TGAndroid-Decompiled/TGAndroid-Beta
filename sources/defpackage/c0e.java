package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class c0e implements i7e {
    public transient byd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            e0e e0eVar = (e0e) this;
            e3 e3Var2 = new e3(e0eVar, e0eVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        byd bydVar = this.a;
        if (bydVar == null) {
            e0e e0eVar = (e0e) this;
            byd bydVar2 = new byd(e0eVar, e0eVar.c);
            this.a = bydVar2;
            return bydVar2;
        }
        return bydVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i7e)) {
            return false;
        }
        return a().equals(((c0e) ((i7e) obj)).a());
    }

    public final int hashCode() {
        return ((eu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((eu2) ((e3) a()).d).toString();
    }
}
