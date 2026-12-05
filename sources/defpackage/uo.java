package defpackage;

import java.util.Arrays;
public final class uo {
    public final int a;
    public final no b;
    public final ko c;
    public final String d;

    public uo(no noVar, ko koVar, String str) {
        this.b = noVar;
        this.c = koVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{noVar, koVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uo)) {
            return false;
        }
        uo uoVar = (uo) obj;
        if (!k3f.a(this.b, uoVar.b) || !k3f.a(this.c, uoVar.c) || !k3f.a(this.d, uoVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
