package defpackage;

import java.util.Arrays;
public final class vp {
    public final int a;
    public final op b;
    public final lp c;
    public final String d;

    public vp(op opVar, lp lpVar, String str) {
        this.b = opVar;
        this.c = lpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{opVar, lpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) obj;
        if (!t5i.a(this.b, vpVar.b) || !t5i.a(this.c, vpVar.c) || !t5i.a(this.d, vpVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
