package defpackage;

import java.util.Arrays;
public final class ded implements vn {
    public static final ded c;
    public final boolean a;
    public final String b;

    static {
        mob mobVar = new mob((byte) 9, false);
        mobVar.b = Boolean.FALSE;
        c = new ded(mobVar);
    }

    public ded(mob mobVar) {
        this.a = ((Boolean) mobVar.b).booleanValue();
        this.b = (String) mobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ded)) {
            return false;
        }
        ded dedVar = (ded) obj;
        if (o0f.a(null, null) && this.a == dedVar.a && o0f.a(this.b, dedVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
