package defpackage;

import java.util.Arrays;
public final class ugf {
    public final kgf a;
    public final Integer b;

    public ugf(hsa hsaVar) {
        this.a = (kgf) hsaVar.b;
        this.b = (Integer) hsaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ugf)) {
            return false;
        }
        ugf ugfVar = (ugf) obj;
        if (ghf.a(this.a, ugfVar.a) && ghf.a(this.b, ugfVar.b) && ghf.a(null, null) && ghf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
