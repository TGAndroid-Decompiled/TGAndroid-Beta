package defpackage;

import java.util.Arrays;
public final class pjd implements xo {
    public static final pjd c;
    public final boolean a;
    public final String b;

    static {
        qgc qgcVar = new qgc((byte) 10, false);
        qgcVar.b = Boolean.FALSE;
        c = new pjd(qgcVar);
    }

    public pjd(qgc qgcVar) {
        this.a = ((Boolean) qgcVar.b).booleanValue();
        this.b = (String) qgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pjd)) {
            return false;
        }
        pjd pjdVar = (pjd) obj;
        if (h6f.a(null, null) && this.a == pjdVar.a && h6f.a(this.b, pjdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
