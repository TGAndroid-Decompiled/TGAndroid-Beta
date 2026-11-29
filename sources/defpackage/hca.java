package defpackage;

import java.util.Map;
public final class hca {
    public static final gca Companion = new Object();
    public static final e46[] d = {null, null, kve.a(new fj8())};
    public final lca a;
    public final qub b;
    public final Map c;

    public hca(int i, lca lcaVar, qub qubVar, Map map) {
        if (1 == (i & 1)) {
            this.a = lcaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = qubVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        fze.a(i, 1, fca.a.d());
        throw null;
    }

    public static hca a(hca hcaVar, lca lcaVar, qub qubVar, Map map, int i) {
        if ((i & 1) != 0) {
            lcaVar = hcaVar.a;
        }
        if ((i & 2) != 0) {
            qubVar = hcaVar.b;
        }
        if ((i & 4) != 0) {
            map = hcaVar.c;
        }
        hcaVar.getClass();
        lcaVar.getClass();
        return new hca(lcaVar, qubVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hca)) {
            return false;
        }
        hca hcaVar = (hca) obj;
        if (pt5.a(this.a, hcaVar.a) && pt5.a(this.b, hcaVar.b) && pt5.a(this.c, hcaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        qub qubVar = this.b;
        if (qubVar == null) {
            hashCode = 0;
        } else {
            hashCode = qubVar.hashCode();
        }
        int i2 = (hashCode2 + hashCode) * 31;
        Map map = this.c;
        if (map != null) {
            i = map.hashCode();
        }
        return i2 + i;
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public hca(lca lcaVar, qub qubVar, Map map) {
        lcaVar.getClass();
        this.a = lcaVar;
        this.b = qubVar;
        this.c = map;
    }
}
