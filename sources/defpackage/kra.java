package defpackage;

import java.util.Map;
public final class kra {
    public static final jra Companion = new Object();
    public static final jf6[] d = {null, null, hff.a(new uw8())};
    public final ora a;
    public final yac b;
    public final Map c;

    public kra(int i, ora oraVar, yac yacVar, Map map) {
        if (1 == (i & 1)) {
            this.a = oraVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = yacVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        pjf.a(i, 1, ira.a.d());
        throw null;
    }

    public static kra a(kra kraVar, ora oraVar, yac yacVar, Map map, int i) {
        if ((i & 1) != 0) {
            oraVar = kraVar.a;
        }
        if ((i & 2) != 0) {
            yacVar = kraVar.b;
        }
        if ((i & 4) != 0) {
            map = kraVar.c;
        }
        kraVar.getClass();
        oraVar.getClass();
        return new kra(oraVar, yacVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kra)) {
            return false;
        }
        kra kraVar = (kra) obj;
        if (n46.a(this.a, kraVar.a) && n46.a(this.b, kraVar.b) && n46.a(this.c, kraVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        yac yacVar = this.b;
        if (yacVar == null) {
            hashCode = 0;
        } else {
            hashCode = yacVar.hashCode();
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

    public kra(ora oraVar, yac yacVar, Map map) {
        oraVar.getClass();
        this.a = oraVar;
        this.b = yacVar;
        this.c = map;
    }
}
