package defpackage;

import java.util.Arrays;
public final class hed implements vn {
    public static final hed c;
    public final boolean a;
    public final String b;

    static {
        qob qobVar = new qob((byte) 9, false);
        qobVar.b = Boolean.FALSE;
        c = new hed(qobVar);
    }

    public hed(qob qobVar) {
        this.a = ((Boolean) qobVar.b).booleanValue();
        this.b = (String) qobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hed)) {
            return false;
        }
        hed hedVar = (hed) obj;
        if (s0f.a(null, null) && this.a == hedVar.a && s0f.a(this.b, hedVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
