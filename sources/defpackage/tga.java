package defpackage;

import java.util.Map;
public final class tga {
    public static final sga Companion = new Object();
    public static final t66[] d = {null, null, q0f.a(new nn8())};
    public final xga a;
    public final izb b;
    public final Map c;

    public tga(int i, xga xgaVar, izb izbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = xgaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = izbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        p4f.a(i, 1, rga.a.d());
        throw null;
    }

    public static tga a(tga tgaVar, xga xgaVar, izb izbVar, Map map, int i) {
        if ((i & 1) != 0) {
            xgaVar = tgaVar.a;
        }
        if ((i & 2) != 0) {
            izbVar = tgaVar.b;
        }
        if ((i & 4) != 0) {
            map = tgaVar.c;
        }
        tgaVar.getClass();
        xgaVar.getClass();
        return new tga(xgaVar, izbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tga)) {
            return false;
        }
        tga tgaVar = (tga) obj;
        if (dw5.a(this.a, tgaVar.a) && dw5.a(this.b, tgaVar.b) && dw5.a(this.c, tgaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        izb izbVar = this.b;
        if (izbVar == null) {
            hashCode = 0;
        } else {
            hashCode = izbVar.hashCode();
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

    public tga(xga xgaVar, izb izbVar, Map map) {
        xgaVar.getClass();
        this.a = xgaVar;
        this.b = izbVar;
        this.c = map;
    }
}
