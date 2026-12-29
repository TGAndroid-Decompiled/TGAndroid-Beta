package defpackage;

import java.util.Map;
public final class oja {
    public static final nja Companion = new Object();
    public static final g96[] d = {null, null, huh.a(new xq8())};
    public final sja a;
    public final qpe b;
    public final Map c;

    public oja(int i, sja sjaVar, qpe qpeVar, Map map) {
        if (1 == (i & 1)) {
            this.a = sjaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = qpeVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        lyh.a(i, 1, mja.a.d());
        throw null;
    }

    public static oja a(oja ojaVar, sja sjaVar, qpe qpeVar, Map map, int i) {
        if ((i & 1) != 0) {
            sjaVar = ojaVar.a;
        }
        if ((i & 2) != 0) {
            qpeVar = ojaVar.b;
        }
        if ((i & 4) != 0) {
            map = ojaVar.c;
        }
        ojaVar.getClass();
        sjaVar.getClass();
        return new oja(sjaVar, qpeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oja)) {
            return false;
        }
        oja ojaVar = (oja) obj;
        if (vy5.a(this.a, ojaVar.a) && vy5.a(this.b, ojaVar.b) && vy5.a(this.c, ojaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        qpe qpeVar = this.b;
        if (qpeVar == null) {
            hashCode = 0;
        } else {
            hashCode = qpeVar.hashCode();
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

    public oja(sja sjaVar, qpe qpeVar, Map map) {
        sjaVar.getClass();
        this.a = sjaVar;
        this.b = qpeVar;
        this.c = map;
    }
}
