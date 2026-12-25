package defpackage;

import java.util.Arrays;
public final class uuf {
    public final ruf a;
    public final Integer b;

    public uuf(t7b t7bVar) {
        this.a = (ruf) t7bVar.b;
        this.b = (Integer) t7bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uuf)) {
            return false;
        }
        uuf uufVar = (uuf) obj;
        if (lif.a(this.a, uufVar.a) && lif.a(this.b, uufVar.b) && lif.a(null, null) && lif.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
