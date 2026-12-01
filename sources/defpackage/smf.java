package defpackage;

import java.util.Arrays;
public final class smf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public smf(dn2 dn2Var) {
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
        if (!(obj instanceof smf)) {
            return false;
        }
        smf smfVar = (smf) obj;
        if (o0f.a(this.a, smfVar.a) && o0f.a(this.b, smfVar.b) && o0f.a(this.c, smfVar.c) && o0f.a(this.d, smfVar.d) && o0f.a(this.e, smfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
