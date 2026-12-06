package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class ruf implements lqd {
    public transient adf a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            yuf yufVar = (yuf) this;
            e3 e3Var2 = new e3(yufVar, yufVar.c, (byte) 1);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        adf adfVar = this.a;
        if (adfVar == null) {
            yuf yufVar = (yuf) this;
            adf adfVar2 = new adf(yufVar, yufVar.c);
            this.a = adfVar2;
            return adfVar2;
        }
        return adfVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lqd)) {
            return false;
        }
        return a().equals(((ruf) ((lqd) obj)).a());
    }

    public final int hashCode() {
        return ((gr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((gr2) ((e3) a()).d).toString();
    }
}
