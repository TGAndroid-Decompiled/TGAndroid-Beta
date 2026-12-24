package defpackage;

import java.util.Arrays;
public final class lbe {
    public final oof a;
    public final Boolean b;
    public final qvf c;

    public lbe(b0e b0eVar) {
        this.a = (oof) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (qvf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lbe)) {
            return false;
        }
        lbe lbeVar = (lbe) obj;
        if (o9f.a(this.a, lbeVar.a) && o9f.a(this.b, lbeVar.b) && o9f.a(null, null) && o9f.a(this.c, lbeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
