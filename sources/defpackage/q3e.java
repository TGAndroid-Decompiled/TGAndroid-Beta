package defpackage;

import java.util.Arrays;
public final class q3e {
    public final ugf a;
    public final Boolean b;
    public final vnf c;

    public q3e(myd mydVar) {
        this.a = (ugf) mydVar.b;
        this.b = (Boolean) mydVar.c;
        this.c = (vnf) mydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q3e)) {
            return false;
        }
        q3e q3eVar = (q3e) obj;
        if (p1f.a(this.a, q3eVar.a) && p1f.a(this.b, q3eVar.b) && p1f.a(null, null) && p1f.a(this.c, q3eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
