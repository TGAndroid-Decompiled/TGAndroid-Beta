package defpackage;

import java.util.Map;
public final class iga {
    public static final hga Companion = new Object();
    public static final o66[] d = {null, null, m0f.a(new gn8())};
    public final mga a;
    public final bzb b;
    public final Map c;

    public iga(int i, mga mgaVar, bzb bzbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = mgaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = bzbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        l4f.a(i, 1, gga.a.d());
        throw null;
    }

    public static iga a(iga igaVar, mga mgaVar, bzb bzbVar, Map map, int i) {
        if ((i & 1) != 0) {
            mgaVar = igaVar.a;
        }
        if ((i & 2) != 0) {
            bzbVar = igaVar.b;
        }
        if ((i & 4) != 0) {
            map = igaVar.c;
        }
        igaVar.getClass();
        mgaVar.getClass();
        return new iga(mgaVar, bzbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iga)) {
            return false;
        }
        iga igaVar = (iga) obj;
        if (yv5.a(this.a, igaVar.a) && yv5.a(this.b, igaVar.b) && yv5.a(this.c, igaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        bzb bzbVar = this.b;
        if (bzbVar == null) {
            hashCode = 0;
        } else {
            hashCode = bzbVar.hashCode();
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

    public iga(mga mgaVar, bzb bzbVar, Map map) {
        mgaVar.getClass();
        this.a = mgaVar;
        this.b = bzbVar;
        this.c = map;
    }
}
