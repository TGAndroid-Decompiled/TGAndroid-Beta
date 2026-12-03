package defpackage;

import java.util.Arrays;
public final class gfd implements ko {
    public static final gfd c;
    public final boolean a;
    public final String b;

    static {
        qib qibVar = new qib((byte) 12, false);
        qibVar.b = Boolean.FALSE;
        c = new gfd(qibVar);
    }

    public gfd(qib qibVar) {
        this.a = ((Boolean) qibVar.b).booleanValue();
        this.b = (String) qibVar.c;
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
