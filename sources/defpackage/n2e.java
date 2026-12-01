package defpackage;

import java.util.Arrays;
public final class n2e {
    public final rff a;
    public final Boolean b;
    public final smf c;

    public n2e(jxd jxdVar) {
        this.a = (rff) jxdVar.b;
        this.b = (Boolean) jxdVar.c;
        this.c = (smf) jxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n2e)) {
            return false;
        }
        n2e n2eVar = (n2e) obj;
        if (o0f.a(this.a, n2eVar.a) && o0f.a(this.b, n2eVar.b) && o0f.a(null, null) && o0f.a(this.c, n2eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
