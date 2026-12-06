package defpackage;

import java.util.Arrays;
public final class qpf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public qpf(vn2 vn2Var) {
        this.a = (Boolean) vn2Var.b;
        this.b = (Boolean) vn2Var.c;
        this.c = (Boolean) vn2Var.d;
        this.d = (Boolean) vn2Var.e;
        this.e = (Boolean) vn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qpf)) {
            return false;
        }
        qpf qpfVar = (qpf) obj;
        if (o3f.a(this.a, qpfVar.a) && o3f.a(this.b, qpfVar.b) && o3f.a(this.c, qpfVar.c) && o3f.a(this.d, qpfVar.d) && o3f.a(this.e, qpfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
