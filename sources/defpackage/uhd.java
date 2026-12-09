package defpackage;

import java.util.Arrays;
public final class uhd implements wo {
    public static final uhd c;
    public final boolean a;
    public final String b;

    static {
        vec vecVar = new vec((byte) 10, false);
        vecVar.b = Boolean.FALSE;
        c = new uhd(vecVar);
    }

    public uhd(vec vecVar) {
        this.a = ((Boolean) vecVar.b).booleanValue();
        this.b = (String) vecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uhd)) {
            return false;
        }
        uhd uhdVar = (uhd) obj;
        if (m4f.a(null, null) && this.a == uhdVar.a && m4f.a(this.b, uhdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
