package defpackage;

import java.util.Arrays;
public final class bnd implements xo {
    public static final bnd c;
    public final boolean a;
    public final String b;

    static {
        zob zobVar = new zob((byte) 12, false);
        zobVar.b = Boolean.FALSE;
        c = new bnd(zobVar);
    }

    public bnd(zob zobVar) {
        this.a = ((Boolean) zobVar.b).booleanValue();
        this.b = (String) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bnd)) {
            return false;
        }
        bnd bndVar = (bnd) obj;
        if (p9f.a(null, null) && this.a == bndVar.a && p9f.a(this.b, bndVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
