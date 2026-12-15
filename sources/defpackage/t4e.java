package defpackage;

import java.util.Arrays;
public final class t4e {
    public final o8f a;
    public final Boolean b;
    public final adf c;

    public t4e(zxd zxdVar) {
        this.a = (o8f) zxdVar.b;
        this.b = (Boolean) zxdVar.c;
        this.c = (adf) zxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t4e)) {
            return false;
        }
        t4e t4eVar = (t4e) obj;
        if (h6f.a(this.a, t4eVar.a) && h6f.a(this.b, t4eVar.b) && h6f.a(null, null) && h6f.a(this.c, t4eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
