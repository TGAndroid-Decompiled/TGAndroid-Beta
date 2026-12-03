package defpackage;

import java.util.Arrays;
public final class vnf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public vnf(rn2 rn2Var) {
        this.a = (Boolean) rn2Var.b;
        this.b = (Boolean) rn2Var.c;
        this.c = (Boolean) rn2Var.d;
        this.d = (Boolean) rn2Var.e;
        this.e = (Boolean) rn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vnf)) {
            return false;
        }
        vnf vnfVar = (vnf) obj;
        if (p1f.a(this.a, vnfVar.a) && p1f.a(this.b, vnfVar.b) && p1f.a(this.c, vnfVar.c) && p1f.a(this.d, vnfVar.d) && p1f.a(this.e, vnfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
