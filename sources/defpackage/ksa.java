package defpackage;

import java.util.Map;
public final class ksa {
    public static final jsa Companion = new Object();
    public static final mf6[] d = {null, null, ngf.a(new ux8())};
    public final osa a;
    public final jcc b;
    public final Map c;

    public ksa(int i, osa osaVar, jcc jccVar, Map map) {
        if (1 == (i & 1)) {
            this.a = osaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = jccVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        wkf.a(i, 1, isa.a.d());
        throw null;
    }

    public static ksa a(ksa ksaVar, osa osaVar, jcc jccVar, Map map, int i) {
        if ((i & 1) != 0) {
            osaVar = ksaVar.a;
        }
        if ((i & 2) != 0) {
            jccVar = ksaVar.b;
        }
        if ((i & 4) != 0) {
            map = ksaVar.c;
        }
        ksaVar.getClass();
        osaVar.getClass();
        return new ksa(osaVar, jccVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksa)) {
            return false;
        }
        ksa ksaVar = (ksa) obj;
        if (q46.a(this.a, ksaVar.a) && q46.a(this.b, ksaVar.b) && q46.a(this.c, ksaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        jcc jccVar = this.b;
        if (jccVar == null) {
            hashCode = 0;
        } else {
            hashCode = jccVar.hashCode();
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

    public ksa(osa osaVar, jcc jccVar, Map map) {
        osaVar.getClass();
        this.a = osaVar;
        this.b = jccVar;
        this.c = map;
    }
}
