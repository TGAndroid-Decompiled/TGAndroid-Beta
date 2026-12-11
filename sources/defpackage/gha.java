package defpackage;

import java.util.Map;
public final class gha {
    public static final fha Companion = new Object();
    public static final y76[] d = {null, null, e1f.a(new ko8())};
    public final kha a;
    public final xzb b;
    public final Map c;

    public gha(int i, kha khaVar, xzb xzbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = khaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = xzbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        b5f.a(i, 1, eha.a.d());
        throw null;
    }

    public static gha a(gha ghaVar, kha khaVar, xzb xzbVar, Map map, int i) {
        if ((i & 1) != 0) {
            khaVar = ghaVar.a;
        }
        if ((i & 2) != 0) {
            xzbVar = ghaVar.b;
        }
        if ((i & 4) != 0) {
            map = ghaVar.c;
        }
        ghaVar.getClass();
        khaVar.getClass();
        return new gha(khaVar, xzbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gha)) {
            return false;
        }
        gha ghaVar = (gha) obj;
        if (fx5.a(this.a, ghaVar.a) && fx5.a(this.b, ghaVar.b) && fx5.a(this.c, ghaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        xzb xzbVar = this.b;
        if (xzbVar == null) {
            hashCode = 0;
        } else {
            hashCode = xzbVar.hashCode();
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

    public gha(kha khaVar, xzb xzbVar, Map map) {
        khaVar.getClass();
        this.a = khaVar;
        this.b = xzbVar;
        this.c = map;
    }
}
