package defpackage;

import java.util.Arrays;
public final class hp {
    public final int a;
    public final ap b;
    public final xo c;
    public final String d;

    public hp(ap apVar, xo xoVar, String str) {
        this.b = apVar;
        this.c = xoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{apVar, xoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        hp hpVar = (hp) obj;
        if (!p9f.a(this.b, hpVar.b) || !p9f.a(this.c, hpVar.c) || !p9f.a(this.d, hpVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
