package defpackage;

import java.util.Map;
public final class bca {
    public static final aca Companion = new Object();
    public static final j36[] d = {null, null, rue.a(new vi8())};
    public final fca a;
    public final eub b;
    public final Map c;

    public bca(int i, fca fcaVar, eub eubVar, Map map) {
        if (1 == (i & 1)) {
            this.a = fcaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = eubVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        tye.a(i, 1, zba.a.d());
        throw null;
    }

    public static bca a(bca bcaVar, fca fcaVar, eub eubVar, Map map, int i) {
        if ((i & 1) != 0) {
            fcaVar = bcaVar.a;
        }
        if ((i & 2) != 0) {
            eubVar = bcaVar.b;
        }
        if ((i & 4) != 0) {
            map = bcaVar.c;
        }
        bcaVar.getClass();
        fcaVar.getClass();
        return new bca(fcaVar, eubVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bca)) {
            return false;
        }
        bca bcaVar = (bca) obj;
        if (us5.a(this.a, bcaVar.a) && us5.a(this.b, bcaVar.b) && us5.a(this.c, bcaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        eub eubVar = this.b;
        if (eubVar == null) {
            hashCode = 0;
        } else {
            hashCode = eubVar.hashCode();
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

    public bca(fca fcaVar, eub eubVar, Map map) {
        fcaVar.getClass();
        this.a = fcaVar;
        this.b = eubVar;
        this.c = map;
    }
}
