package defpackage;

import java.util.Arrays;
public final class q2e {
    public final uff a;
    public final Boolean b;
    public final vmf c;

    public q2e(mxd mxdVar) {
        this.a = (uff) mxdVar.b;
        this.b = (Boolean) mxdVar.c;
        this.c = (vmf) mxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q2e)) {
            return false;
        }
        q2e q2eVar = (q2e) obj;
        if (r0f.a(this.a, q2eVar.a) && r0f.a(this.b, q2eVar.b) && r0f.a(null, null) && r0f.a(this.c, q2eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
