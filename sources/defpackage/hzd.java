package defpackage;

import java.util.Arrays;
public final class hzd {
    public final e3f a;
    public final Boolean b;
    public final p7f c;

    public hzd(jxd jxdVar) {
        this.a = (e3f) jxdVar.b;
        this.b = (Boolean) jxdVar.c;
        this.c = (p7f) jxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hzd)) {
            return false;
        }
        hzd hzdVar = (hzd) obj;
        if (o0f.a(this.a, hzdVar.a) && o0f.a(this.b, hzdVar.b) && o0f.a(null, null) && o0f.a(this.c, hzdVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
