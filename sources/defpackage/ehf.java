package defpackage;

import java.util.Arrays;
public final class ehf {
    public final bhf a;
    public final Integer b;

    public ehf(qec qecVar) {
        this.a = (bhf) qecVar.b;
        this.b = (Integer) qecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ehf)) {
            return false;
        }
        ehf ehfVar = (ehf) obj;
        if (d4f.a(this.a, ehfVar.a) && d4f.a(this.b, ehfVar.b) && d4f.a(null, null) && d4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
