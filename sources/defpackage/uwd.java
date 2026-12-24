package defpackage;

import java.util.Arrays;
public final class uwd implements yp {
    public static final uwd c;
    public final boolean a;
    public final String b;

    static {
        s8b s8bVar = new s8b((byte) 14, false);
        s8bVar.b = Boolean.FALSE;
        c = new uwd(s8bVar);
    }

    public uwd(s8b s8bVar) {
        this.a = ((Boolean) s8bVar.b).booleanValue();
        this.b = (String) s8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uwd)) {
            return false;
        }
        uwd uwdVar = (uwd) obj;
        if (tjf.a(null, null) && this.a == uwdVar.a && tjf.a(this.b, uwdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
