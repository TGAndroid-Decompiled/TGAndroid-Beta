package defpackage;

import java.util.Map;
public final class lea {
    public static final kea Companion = new Object();
    public static final k56[] d = {null, null, xxe.a(new il8())};
    public final pea a;
    public final qwb b;
    public final Map c;

    public lea(int i, pea peaVar, qwb qwbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = peaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = qwbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        q1f.a(i, 1, jea.a.d());
        throw null;
    }

    public static lea a(lea leaVar, pea peaVar, qwb qwbVar, Map map, int i) {
        if ((i & 1) != 0) {
            peaVar = leaVar.a;
        }
        if ((i & 2) != 0) {
            qwbVar = leaVar.b;
        }
        if ((i & 4) != 0) {
            map = leaVar.c;
        }
        leaVar.getClass();
        peaVar.getClass();
        return new lea(peaVar, qwbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lea)) {
            return false;
        }
        lea leaVar = (lea) obj;
        if (vu5.a(this.a, leaVar.a) && vu5.a(this.b, leaVar.b) && vu5.a(this.c, leaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        qwb qwbVar = this.b;
        if (qwbVar == null) {
            hashCode = 0;
        } else {
            hashCode = qwbVar.hashCode();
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

    public lea(pea peaVar, qwb qwbVar, Map map) {
        peaVar.getClass();
        this.a = peaVar;
        this.b = qwbVar;
        this.c = map;
    }
}
