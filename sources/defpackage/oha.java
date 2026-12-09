package defpackage;

import java.util.Map;
public final class oha {
    public static final nha Companion = new Object();
    public static final a86[] d = {null, null, n1f.a(new uo8())};
    public final sha a;
    public final c0c b;
    public final Map c;

    public oha(int i, sha shaVar, c0c c0cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = shaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = c0cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        k5f.a(i, 1, mha.a.d());
        throw null;
    }

    public static oha a(oha ohaVar, sha shaVar, c0c c0cVar, Map map, int i) {
        if ((i & 1) != 0) {
            shaVar = ohaVar.a;
        }
        if ((i & 2) != 0) {
            c0cVar = ohaVar.b;
        }
        if ((i & 4) != 0) {
            map = ohaVar.c;
        }
        ohaVar.getClass();
        shaVar.getClass();
        return new oha(shaVar, c0cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oha)) {
            return false;
        }
        oha ohaVar = (oha) obj;
        if (hx5.a(this.a, ohaVar.a) && hx5.a(this.b, ohaVar.b) && hx5.a(this.c, ohaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        c0c c0cVar = this.b;
        if (c0cVar == null) {
            hashCode = 0;
        } else {
            hashCode = c0cVar.hashCode();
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

    public oha(sha shaVar, c0c c0cVar, Map map) {
        shaVar.getClass();
        this.a = shaVar;
        this.b = c0cVar;
        this.c = map;
    }
}
