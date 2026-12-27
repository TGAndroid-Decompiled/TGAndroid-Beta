package defpackage;

import java.util.Arrays;
public final class gq {
    public final int a;
    public final zp b;
    public final wp c;
    public final String d;

    public gq(zp zpVar, wp wpVar, String str) {
        this.b = zpVar;
        this.c = wpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{zpVar, wpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gq)) {
            return false;
        }
        gq gqVar = (gq) obj;
        if (!a3h.a(this.b, gqVar.b) || !a3h.a(this.c, gqVar.c) || !a3h.a(this.d, gqVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
