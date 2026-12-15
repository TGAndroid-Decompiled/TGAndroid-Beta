package defpackage;

import java.util.Arrays;
public final class rjd implements xo {
    public static final rjd c;
    public final boolean a;
    public final String b;

    static {
        sgc sgcVar = new sgc((byte) 10, false);
        sgcVar.b = Boolean.FALSE;
        c = new rjd(sgcVar);
    }

    public rjd(sgc sgcVar) {
        this.a = ((Boolean) sgcVar.b).booleanValue();
        this.b = (String) sgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rjd)) {
            return false;
        }
        rjd rjdVar = (rjd) obj;
        if (j6f.a(null, null) && this.a == rjdVar.a && j6f.a(this.b, rjdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
