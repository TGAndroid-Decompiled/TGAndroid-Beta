package defpackage;

import java.util.Map;
public final class uia {
    public static final tia Companion = new Object();
    public static final x86[] d = {null, null, k3f.a(new op8())};
    public final yia a;
    public final x1c b;
    public final Map c;

    public uia(int i, yia yiaVar, x1c x1cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = yiaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = x1cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        h7f.a(i, 1, sia.a.d());
        throw null;
    }

    public static uia a(uia uiaVar, yia yiaVar, x1c x1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            yiaVar = uiaVar.a;
        }
        if ((i & 2) != 0) {
            x1cVar = uiaVar.b;
        }
        if ((i & 4) != 0) {
            map = uiaVar.c;
        }
        uiaVar.getClass();
        yiaVar.getClass();
        return new uia(yiaVar, x1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uia)) {
            return false;
        }
        uia uiaVar = (uia) obj;
        if (ey5.a(this.a, uiaVar.a) && ey5.a(this.b, uiaVar.b) && ey5.a(this.c, uiaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        x1c x1cVar = this.b;
        if (x1cVar == null) {
            hashCode = 0;
        } else {
            hashCode = x1cVar.hashCode();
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

    public uia(yia yiaVar, x1c x1cVar, Map map) {
        yiaVar.getClass();
        this.a = yiaVar;
        this.b = x1cVar;
        this.c = map;
    }
}
