package defpackage;

import java.util.Arrays;
public final class dwf {
    public final awf a;
    public final Integer b;

    public dwf(s8b s8bVar) {
        this.a = (awf) s8bVar.b;
        this.b = (Integer) s8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dwf)) {
            return false;
        }
        dwf dwfVar = (dwf) obj;
        if (tjf.a(this.a, dwfVar.a) && tjf.a(this.b, dwfVar.b) && tjf.a(null, null) && tjf.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
