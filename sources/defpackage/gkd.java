package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class gkd implements rrd {
    public transient cid a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            jkd jkdVar = (jkd) this;
            e3 e3Var2 = new e3(jkdVar, jkdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        cid cidVar = this.a;
        if (cidVar == null) {
            jkd jkdVar = (jkd) this;
            cid cidVar2 = new cid(jkdVar, jkdVar.c);
            this.a = cidVar2;
            return cidVar2;
        }
        return cidVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rrd)) {
            return false;
        }
        return a().equals(((gkd) ((rrd) obj)).a());
    }

    public final int hashCode() {
        return ((cr2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((cr2) ((e3) a()).d).toString();
    }
}
