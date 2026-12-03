package defpackage;

import java.util.Map;
public final class bfa {
    public static final afa Companion = new Object();
    public static final f66[] d = {null, null, vye.a(new zl8())};
    public final ffa a;
    public final kxb b;
    public final Map c;

    public bfa(int i, ffa ffaVar, kxb kxbVar, Map map) {
        if (1 == (i & 1)) {
            this.a = ffaVar;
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
        o2f.a(i, 1, zea.a.d());
        throw null;
    }

    public static bfa a(bfa bfaVar, ffa ffaVar, kxb kxbVar, Map map, int i) {
        if ((i & 1) != 0) {
            ffaVar = bfaVar.a;
        }
        if ((i & 2) != 0) {
            kxbVar = bfaVar.b;
        }
        if ((i & 4) != 0) {
            map = bfaVar.c;
        }
        bfaVar.getClass();
        ffaVar.getClass();
        return new bfa(ffaVar, kxbVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfa)) {
            return false;
        }
        bfa bfaVar = (bfa) obj;
        if (qv5.a(this.a, bfaVar.a) && qv5.a(this.b, bfaVar.b) && qv5.a(this.c, bfaVar.c)) {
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

    public bfa(ffa ffaVar, kxb kxbVar, Map map) {
        ffaVar.getClass();
        this.a = ffaVar;
        this.b = kxbVar;
        this.c = map;
    }
}
