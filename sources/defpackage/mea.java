package defpackage;

import java.util.Map;
public final class mea {
    public static final lea Companion = new Object();
    public static final j56[] d = {null, null, yxe.a(new jl8())};
    public final qea a;
    public final swb b;
    public final Map c;

    public mea(int i, qea qeaVar, swb swbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = qeaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = swbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        r1f.a(i, 1, kea.a.d());
        throw null;
    }

    public static mea a(mea meaVar, qea qeaVar, swb swbVar, Map map, int i) {
        if ((i & 1) != 0) {
            qeaVar = meaVar.a;
        }
        if ((i & 2) != 0) {
            swbVar = meaVar.b;
        }
        if ((i & 4) != 0) {
            map = meaVar.c;
        }
        meaVar.getClass();
        qeaVar.getClass();
        return new mea(qeaVar, swbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mea)) {
            return false;
        }
        mea meaVar = (mea) obj;
        if (uu5.a(this.a, meaVar.a) && uu5.a(this.b, meaVar.b) && uu5.a(this.c, meaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        swb swbVar = this.b;
        if (swbVar == null) {
            hashCode = 0;
        } else {
            hashCode = swbVar.hashCode();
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

    public mea(qea qeaVar, swb swbVar, Map map) {
        qeaVar.getClass();
        this.a = qeaVar;
        this.b = swbVar;
        this.c = map;
    }
}
