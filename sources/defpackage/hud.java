package defpackage;

import java.util.Arrays;
public final class hud implements yo {
    public static final hud c;
    public final boolean a;
    public final String b;

    static {
        iga igaVar = new iga((byte) 17, false);
        igaVar.b = Boolean.FALSE;
        c = new hud(igaVar);
    }

    public hud(iga igaVar) {
        this.a = ((Boolean) igaVar.b).booleanValue();
        this.b = (String) igaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hud)) {
            return false;
        }
        hud hudVar = (hud) obj;
        if (ghf.a(null, null) && this.a == hudVar.a && ghf.a(this.b, hudVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
