package defpackage;

import java.util.Arrays;
public final class tmf {
    public final qmf a;
    public final Integer b;

    public tmf(zob zobVar) {
        this.a = (qmf) zobVar.b;
        this.b = (Integer) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tmf)) {
            return false;
        }
        tmf tmfVar = (tmf) obj;
        if (p9f.a(this.a, tmfVar.a) && p9f.a(this.b, tmfVar.b) && p9f.a(null, null) && p9f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
