package defpackage;

import java.util.Map;
public final class tia {
    public static final sia Companion = new Object();
    public static final w86[] d = {null, null, i3f.a(new np8())};
    public final xia a;
    public final v1c b;
    public final Map c;

    public tia(int i, xia xiaVar, v1c v1cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = xiaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = v1cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        f7f.a(i, 1, ria.a.d());
        throw null;
    }

    public static tia a(tia tiaVar, xia xiaVar, v1c v1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            xiaVar = tiaVar.a;
        }
        if ((i & 2) != 0) {
            v1cVar = tiaVar.b;
        }
        if ((i & 4) != 0) {
            map = tiaVar.c;
        }
        tiaVar.getClass();
        xiaVar.getClass();
        return new tia(xiaVar, v1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tia)) {
            return false;
        }
        tia tiaVar = (tia) obj;
        if (dy5.a(this.a, tiaVar.a) && dy5.a(this.b, tiaVar.b) && dy5.a(this.c, tiaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        v1c v1cVar = this.b;
        if (v1cVar == null) {
            hashCode = 0;
        } else {
            hashCode = v1cVar.hashCode();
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

    public tia(xia xiaVar, v1c v1cVar, Map map) {
        xiaVar.getClass();
        this.a = xiaVar;
        this.b = v1cVar;
        this.c = map;
    }
}
