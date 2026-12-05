package defpackage;

import java.util.Arrays;
public final class vgd implements ko {
    public static final vgd c;
    public final boolean a;
    public final String b;

    static {
        dkb dkbVar = new dkb((byte) 12, false);
        dkbVar.b = Boolean.FALSE;
        c = new vgd(dkbVar);
    }

    public vgd(dkb dkbVar) {
        this.a = ((Boolean) dkbVar.b).booleanValue();
        this.b = (String) dkbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vgd)) {
            return false;
        }
        vgd vgdVar = (vgd) obj;
        if (k3f.a(null, null) && this.a == vgdVar.a && k3f.a(this.b, vgdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
