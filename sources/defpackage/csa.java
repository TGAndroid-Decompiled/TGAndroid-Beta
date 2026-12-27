package defpackage;

import java.util.Map;
public final class csa {
    public static final bsa Companion = new Object();
    public static final ef6[] d = {null, null, wzg.a(new px8())};
    public final gsa a;
    public final nvd b;
    public final Map c;

    public csa(int i, gsa gsaVar, nvd nvdVar, Map map) {
        if (1 == (i & 1)) {
            this.a = gsaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = nvdVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        e4h.a(i, 1, asa.a.d());
        throw null;
    }

    public static csa a(csa csaVar, gsa gsaVar, nvd nvdVar, Map map, int i) {
        if ((i & 1) != 0) {
            gsaVar = csaVar.a;
        }
        if ((i & 2) != 0) {
            nvdVar = csaVar.b;
        }
        if ((i & 4) != 0) {
            map = csaVar.c;
        }
        csaVar.getClass();
        gsaVar.getClass();
        return new csa(gsaVar, nvdVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csa)) {
            return false;
        }
        csa csaVar = (csa) obj;
        if (i46.a(this.a, csaVar.a) && i46.a(this.b, csaVar.b) && i46.a(this.c, csaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        nvd nvdVar = this.b;
        if (nvdVar == null) {
            hashCode = 0;
        } else {
            hashCode = nvdVar.hashCode();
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

    public csa(gsa gsaVar, nvd nvdVar, Map map) {
        gsaVar.getClass();
        this.a = gsaVar;
        this.b = nvdVar;
        this.c = map;
    }
}
