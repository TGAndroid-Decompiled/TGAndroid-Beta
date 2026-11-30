package defpackage;

import java.util.Map;
public final class hda {
    public static final gda Companion = new Object();
    public static final m46[] d = {null, null, swe.a(new dk8())};
    public final lda a;
    public final lvb b;
    public final Map c;

    public hda(int i, lda ldaVar, lvb lvbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = ldaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = lvbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        n0f.a(i, 1, fda.a.d());
        throw null;
    }

    public static hda a(hda hdaVar, lda ldaVar, lvb lvbVar, Map map, int i) {
        if ((i & 1) != 0) {
            ldaVar = hdaVar.a;
        }
        if ((i & 2) != 0) {
            lvbVar = hdaVar.b;
        }
        if ((i & 4) != 0) {
            map = hdaVar.c;
        }
        hdaVar.getClass();
        ldaVar.getClass();
        return new hda(ldaVar, lvbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hda)) {
            return false;
        }
        hda hdaVar = (hda) obj;
        if (xt5.a(this.a, hdaVar.a) && xt5.a(this.b, hdaVar.b) && xt5.a(this.c, hdaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        lvb lvbVar = this.b;
        if (lvbVar == null) {
            hashCode = 0;
        } else {
            hashCode = lvbVar.hashCode();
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

    public hda(lda ldaVar, lvb lvbVar, Map map) {
        ldaVar.getClass();
        this.a = ldaVar;
        this.b = lvbVar;
        this.c = map;
    }
}
