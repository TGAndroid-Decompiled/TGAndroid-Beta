package defpackage;

import java.util.Map;
public final class uha {
    public static final tha Companion = new Object();
    public static final c96[] d = {null, null, oqh.a(new fp8())};
    public final yha a;
    public final pme b;
    public final Map c;

    public uha(int i, yha yhaVar, pme pmeVar, Map map) {
        if (1 == (i & 1)) {
            this.a = yhaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = pmeVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        xuh.a(i, 1, sha.a.d());
        throw null;
    }

    public static uha a(uha uhaVar, yha yhaVar, pme pmeVar, Map map, int i) {
        if ((i & 1) != 0) {
            yhaVar = uhaVar.a;
        }
        if ((i & 2) != 0) {
            pmeVar = uhaVar.b;
        }
        if ((i & 4) != 0) {
            map = uhaVar.c;
        }
        uhaVar.getClass();
        yhaVar.getClass();
        return new uha(yhaVar, pmeVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uha)) {
            return false;
        }
        uha uhaVar = (uha) obj;
        if (uy5.a(this.a, uhaVar.a) && uy5.a(this.b, uhaVar.b) && uy5.a(this.c, uhaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        pme pmeVar = this.b;
        if (pmeVar == null) {
            hashCode = 0;
        } else {
            hashCode = pmeVar.hashCode();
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

    public uha(yha yhaVar, pme pmeVar, Map map) {
        yhaVar.getClass();
        this.a = yhaVar;
        this.b = pmeVar;
        this.c = map;
    }
}
