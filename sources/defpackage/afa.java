package defpackage;

import java.util.Map;
public final class afa {
    public static final zea Companion = new Object();
    public static final d66[] d = {null, null, vye.a(new yl8())};
    public final efa a;
    public final kxb b;
    public final Map c;

    public afa(int i, efa efaVar, kxb kxbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = efaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = kxbVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        o2f.a(i, 1, yea.a.d());
        throw null;
    }

    public static afa a(afa afaVar, efa efaVar, kxb kxbVar, Map map, int i) {
        if ((i & 1) != 0) {
            efaVar = afaVar.a;
        }
        if ((i & 2) != 0) {
            kxbVar = afaVar.b;
        }
        if ((i & 4) != 0) {
            map = afaVar.c;
        }
        afaVar.getClass();
        efaVar.getClass();
        return new afa(efaVar, kxbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afa)) {
            return false;
        }
        afa afaVar = (afa) obj;
        if (ov5.a(this.a, afaVar.a) && ov5.a(this.b, afaVar.b) && ov5.a(this.c, afaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        kxb kxbVar = this.b;
        if (kxbVar == null) {
            hashCode = 0;
        } else {
            hashCode = kxbVar.hashCode();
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

    public afa(efa efaVar, kxb kxbVar, Map map) {
        efaVar.getClass();
        this.a = efaVar;
        this.b = kxbVar;
        this.c = map;
    }
}
