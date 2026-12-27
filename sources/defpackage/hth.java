package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class hth implements fpf {
    public transient qbh a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            oth othVar = (oth) this;
            e3 e3Var2 = new e3(othVar, othVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        qbh qbhVar = this.a;
        if (qbhVar == null) {
            oth othVar = (oth) this;
            qbh qbhVar2 = new qbh(othVar, othVar.c);
            this.a = qbhVar2;
            return qbhVar2;
        }
        return qbhVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fpf)) {
            return false;
        }
        return a().equals(((hth) ((fpf) obj)).a());
    }

    public final int hashCode() {
        return ((wt2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((wt2) ((e3) a()).d).toString();
    }
}
