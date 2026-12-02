package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class sid implements cqd {
    public transient ogd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            uid uidVar = (uid) this;
            e3 e3Var2 = new e3(uidVar, uidVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ogd ogdVar = this.a;
        if (ogdVar == null) {
            uid uidVar = (uid) this;
            ogd ogdVar2 = new ogd(uidVar, uidVar.c);
            this.a = ogdVar2;
            return ogdVar2;
        }
        return ogdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cqd)) {
            return false;
        }
        return a().equals(((sid) ((cqd) obj)).a());
    }

    public final int hashCode() {
        return ((br2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((br2) ((e3) a()).d).toString();
    }
}
