package defpackage;

import java.util.Arrays;
public final class qje {
    public final rwf a;
    public final Boolean b;
    public final r3g c;

    public qje(x3e x3eVar) {
        this.a = (rwf) x3eVar.b;
        this.b = (Boolean) x3eVar.c;
        this.c = (r3g) x3eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qje)) {
            return false;
        }
        qje qjeVar = (qje) obj;
        if (lif.a(this.a, qjeVar.a) && lif.a(this.b, qjeVar.b) && lif.a(null, null) && lif.a(this.c, qjeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
