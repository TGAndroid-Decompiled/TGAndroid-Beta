package defpackage;

import java.util.Map;
public final class qia {
    public static final pia Companion = new Object();
    public static final u86[] d = {null, null, y2f.a(new kp8())};
    public final uia a;
    public final o1c b;
    public final Map c;

    public qia(int i, uia uiaVar, o1c o1cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = uiaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = o1cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        v6f.a(i, 1, oia.a.d());
        throw null;
    }

    public static qia a(qia qiaVar, uia uiaVar, o1c o1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            uiaVar = qiaVar.a;
        }
        if ((i & 2) != 0) {
            o1cVar = qiaVar.b;
        }
        if ((i & 4) != 0) {
            map = qiaVar.c;
        }
        qiaVar.getClass();
        uiaVar.getClass();
        return new qia(uiaVar, o1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qia)) {
            return false;
        }
        qia qiaVar = (qia) obj;
        if (by5.a(this.a, qiaVar.a) && by5.a(this.b, qiaVar.b) && by5.a(this.c, qiaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        o1c o1cVar = this.b;
        if (o1cVar == null) {
            hashCode = 0;
        } else {
            hashCode = o1cVar.hashCode();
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

    public qia(uia uiaVar, o1c o1cVar, Map map) {
        uiaVar.getClass();
        this.a = uiaVar;
        this.b = o1cVar;
        this.c = map;
    }
}
