package defpackage;

import java.util.Arrays;
public final class tp {
    public final int a;
    public final mp b;
    public final jp c;
    public final String d;

    public tp(mp mpVar, jp jpVar, String str) {
        this.b = mpVar;
        this.c = jpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{mpVar, jpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        if (!kxh.a(this.b, tpVar.b) || !kxh.a(this.c, tpVar.c) || !kxh.a(this.d, tpVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
