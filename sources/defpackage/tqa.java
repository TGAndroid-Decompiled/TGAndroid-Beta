package defpackage;

import java.util.Map;
public final class tqa {
    public static final sqa Companion = new Object();
    public static final de6[] d = {null, null, aef.a(new hw8())};
    public final xqa a;
    public final hac b;
    public final Map c;

    public tqa(int i, xqa xqaVar, hac hacVar, Map map) {
        if (1 == (i & 1)) {
            this.a = xqaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = hacVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        jif.a(i, 1, rqa.a.d());
        throw null;
    }

    public static tqa a(tqa tqaVar, xqa xqaVar, hac hacVar, Map map, int i) {
        if ((i & 1) != 0) {
            xqaVar = tqaVar.a;
        }
        if ((i & 2) != 0) {
            hacVar = tqaVar.b;
        }
        if ((i & 4) != 0) {
            map = tqaVar.c;
        }
        tqaVar.getClass();
        xqaVar.getClass();
        return new tqa(xqaVar, hacVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tqa)) {
            return false;
        }
        tqa tqaVar = (tqa) obj;
        if (j36.a(this.a, tqaVar.a) && j36.a(this.b, tqaVar.b) && j36.a(this.c, tqaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        hac hacVar = this.b;
        if (hacVar == null) {
            hashCode = 0;
        } else {
            hashCode = hacVar.hashCode();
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

    public tqa(xqa xqaVar, hac hacVar, Map map) {
        xqaVar.getClass();
        this.a = xqaVar;
        this.b = hacVar;
        this.c = map;
    }
}
