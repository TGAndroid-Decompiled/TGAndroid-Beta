package defpackage;

import java.util.Map;
public final class gda {
    public static final fda Companion = new Object();
    public static final v56[] d = {null, null, h2i.a(new dm8())};
    public final kda a;
    public final mye b;
    public final Map c;

    public gda(int i, kda kdaVar, mye myeVar, Map map) {
        if (1 == (i & 1)) {
            this.a = kdaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = myeVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        u6i.a(i, 1, eda.a.d());
        throw null;
    }

    public static gda a(gda gdaVar, kda kdaVar, mye myeVar, Map map, int i) {
        if ((i & 1) != 0) {
            kdaVar = gdaVar.a;
        }
        if ((i & 2) != 0) {
            myeVar = gdaVar.b;
        }
        if ((i & 4) != 0) {
            map = gdaVar.c;
        }
        gdaVar.getClass();
        kdaVar.getClass();
        return new gda(kdaVar, myeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gda)) {
            return false;
        }
        gda gdaVar = (gda) obj;
        if (lv5.a(this.a, gdaVar.a) && lv5.a(this.b, gdaVar.b) && lv5.a(this.c, gdaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        mye myeVar = this.b;
        if (myeVar == null) {
            hashCode = 0;
        } else {
            hashCode = myeVar.hashCode();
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

    public gda(kda kdaVar, mye myeVar, Map map) {
        kdaVar.getClass();
        this.a = kdaVar;
        this.b = myeVar;
        this.c = map;
    }
}
