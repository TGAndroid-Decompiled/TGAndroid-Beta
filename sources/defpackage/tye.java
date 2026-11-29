package defpackage;

import java.util.Arrays;
public final class tye {
    public final jye a;
    public final Integer b;

    public tye(ufb ufbVar) {
        this.a = (jye) ufbVar.b;
        this.b = (Integer) ufbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tye)) {
            return false;
        }
        tye tyeVar = (tye) obj;
        if (fye.a(this.a, tyeVar.a) && fye.a(this.b, tyeVar.b) && fye.a(null, null) && fye.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
