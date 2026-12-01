package defpackage;

import java.util.Arrays;
public final class ged implements vn {
    public static final ged c;
    public final boolean a;
    public final String b;

    static {
        pob pobVar = new pob((byte) 9, false);
        pobVar.b = Boolean.FALSE;
        c = new ged(pobVar);
    }

    public ged(pob pobVar) {
        this.a = ((Boolean) pobVar.b).booleanValue();
        this.b = (String) pobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ged)) {
            return false;
        }
        ged gedVar = (ged) obj;
        if (r0f.a(null, null) && this.a == gedVar.a && r0f.a(this.b, gedVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
