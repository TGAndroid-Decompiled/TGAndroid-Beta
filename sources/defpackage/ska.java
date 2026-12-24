package defpackage;

import java.util.Map;
public final class ska {
    public static final rka Companion = new Object();
    public static final l96[] d = {null, null, q6f.a(new gr8())};
    public final wka a;
    public final m4c b;
    public final Map c;

    public ska(int i, wka wkaVar, m4c m4cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = wkaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = m4cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        paf.a(i, 1, qka.a.d());
        throw null;
    }

    public static ska a(ska skaVar, wka wkaVar, m4c m4cVar, Map map, int i) {
        if ((i & 1) != 0) {
            wkaVar = skaVar.a;
        }
        if ((i & 2) != 0) {
            m4cVar = skaVar.b;
        }
        if ((i & 4) != 0) {
            map = skaVar.c;
        }
        skaVar.getClass();
        wkaVar.getClass();
        return new ska(wkaVar, m4cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ska)) {
            return false;
        }
        ska skaVar = (ska) obj;
        if (ry5.a(this.a, skaVar.a) && ry5.a(this.b, skaVar.b) && ry5.a(this.c, skaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        m4c m4cVar = this.b;
        if (m4cVar == null) {
            hashCode = 0;
        } else {
            hashCode = m4cVar.hashCode();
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

    public ska(wka wkaVar, m4c m4cVar, Map map) {
        wkaVar.getClass();
        this.a = wkaVar;
        this.b = m4cVar;
        this.c = map;
    }
}
