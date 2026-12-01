package defpackage;

import java.util.Map;
import java.util.Set;
public abstract class shd implements bpd {
    public transient ofd a;
    public transient e3 b;

    public final Map a() {
        e3 e3Var = this.b;
        if (e3Var == null) {
            uhd uhdVar = (uhd) this;
            e3 e3Var2 = new e3(uhdVar, uhdVar.c, (byte) 2);
            this.b = e3Var2;
            return e3Var2;
        }
        return e3Var;
    }

    public final Set b() {
        ofd ofdVar = this.a;
        if (ofdVar == null) {
            uhd uhdVar = (uhd) this;
            ofd ofdVar2 = new ofd(uhdVar, uhdVar.c);
            this.a = ofdVar2;
            return ofdVar2;
        }
        return ofdVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bpd)) {
            return false;
        }
        return a().equals(((shd) ((bpd) obj)).a());
    }

    public final int hashCode() {
        return ((oq2) ((e3) a()).d).hashCode();
    }

    public final String toString() {
        return ((oq2) ((e3) a()).d).toString();
    }
}
