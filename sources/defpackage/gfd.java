package defpackage;

import java.util.Arrays;
public final class gfd implements jo {
    public static final gfd c;
    public final boolean a;
    public final String b;

    static {
        pib pibVar = new pib((byte) 12, false);
        pibVar.b = Boolean.FALSE;
        c = new gfd(pibVar);
    }

    public gfd(pib pibVar) {
        this.a = ((Boolean) pibVar.b).booleanValue();
        this.b = (String) pibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gfd)) {
            return false;
        }
        gfd gfdVar = (gfd) obj;
        if (p1f.a(null, null) && this.a == gfdVar.a && p1f.a(this.b, gfdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
