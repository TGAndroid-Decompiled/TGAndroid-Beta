package defpackage;

import java.util.Arrays;
public final class bhd implements po {
    public static final bhd c;
    public final boolean a;
    public final String b;

    static {
        bec becVar = new bec((byte) 10, false);
        becVar.b = Boolean.FALSE;
        c = new bhd(becVar);
    }

    public bhd(bec becVar) {
        this.a = ((Boolean) becVar.b).booleanValue();
        this.b = (String) becVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bhd)) {
            return false;
        }
        bhd bhdVar = (bhd) obj;
        if (o3f.a(null, null) && this.a == bhdVar.a && o3f.a(this.b, bhdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
