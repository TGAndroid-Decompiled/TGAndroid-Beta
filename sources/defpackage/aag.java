package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class aag implements y5e {
    public transient ksf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            hag hagVar = (hag) this;
            e3 e3Var2 = new e3(hagVar, hagVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ksf ksfVar = this.a;
        if (ksfVar == null) {
            hag hagVar = (hag) this;
            ksf ksfVar2 = new ksf(hagVar, hagVar.c);
            this.a = ksfVar2;
            return ksfVar2;
        }
        return ksfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y5e)) {
            return false;
        }
        return a().equals(((aag) ((y5e) obj)).a());
    }

    public final int hashCode() {
        return ((eu2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((eu2) ((e3) a()).d).toString();
    }
}
