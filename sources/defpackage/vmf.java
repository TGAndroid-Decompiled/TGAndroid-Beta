package defpackage;

import java.util.Arrays;
public final class vmf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public vmf(dn2 dn2Var) {
        this.a = (Boolean) dn2Var.b;
        this.b = (Boolean) dn2Var.c;
        this.c = (Boolean) dn2Var.d;
        this.d = (Boolean) dn2Var.e;
        this.e = (Boolean) dn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vmf)) {
            return false;
        }
        vmf vmfVar = (vmf) obj;
        if (r0f.a(this.a, vmfVar.a) && r0f.a(this.b, vmfVar.b) && r0f.a(this.c, vmfVar.c) && r0f.a(this.d, vmfVar.d) && r0f.a(this.e, vmfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
