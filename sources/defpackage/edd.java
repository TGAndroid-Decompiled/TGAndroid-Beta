package defpackage;

import java.util.Arrays;
public final class edd implements wn {
    public static final edd c;
    public final boolean a;
    public final String b;

    static {
        ylc ylcVar = new ylc((byte) 7, false);
        ylcVar.b = Boolean.FALSE;
        c = new edd(ylcVar);
    }

    public edd(ylc ylcVar) {
        this.a = ((Boolean) ylcVar.b).booleanValue();
        this.b = (String) ylcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof edd)) {
            return false;
        }
        edd eddVar = (edd) obj;
        if (nze.a(null, null) && this.a == eddVar.a && nze.a(this.b, eddVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
