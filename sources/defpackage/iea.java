package defpackage;

import java.util.Map;
public final class iea {
    public static final hea Companion = new Object();
    public static final j56[] d = {null, null, uxe.a(new fl8())};
    public final mea a;
    public final nwb b;
    public final Map c;

    public iea(int i, mea meaVar, nwb nwbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = meaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = nwbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        n1f.a(i, 1, gea.a.d());
        throw null;
    }

    public static iea a(iea ieaVar, mea meaVar, nwb nwbVar, Map map, int i) {
        if ((i & 1) != 0) {
            meaVar = ieaVar.a;
        }
        if ((i & 2) != 0) {
            nwbVar = ieaVar.b;
        }
        if ((i & 4) != 0) {
            map = ieaVar.c;
        }
        ieaVar.getClass();
        meaVar.getClass();
        return new iea(meaVar, nwbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iea)) {
            return false;
        }
        iea ieaVar = (iea) obj;
        if (uu5.a(this.a, ieaVar.a) && uu5.a(this.b, ieaVar.b) && uu5.a(this.c, ieaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        nwb nwbVar = this.b;
        if (nwbVar == null) {
            hashCode = 0;
        } else {
            hashCode = nwbVar.hashCode();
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

    public iea(mea meaVar, nwb nwbVar, Map map) {
        meaVar.getClass();
        this.a = meaVar;
        this.b = nwbVar;
        this.c = map;
    }
}
