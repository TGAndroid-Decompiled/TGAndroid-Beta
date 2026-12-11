package defpackage;

import java.util.Arrays;
public final class bqf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public bqf(ao2 ao2Var) {
        this.a = (Boolean) ao2Var.b;
        this.b = (Boolean) ao2Var.c;
        this.c = (Boolean) ao2Var.d;
        this.d = (Boolean) ao2Var.e;
        this.e = (Boolean) ao2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bqf)) {
            return false;
        }
        bqf bqfVar = (bqf) obj;
        if (d4f.a(this.a, bqfVar.a) && d4f.a(this.b, bqfVar.b) && d4f.a(this.c, bqfVar.c) && d4f.a(this.d, bqfVar.d) && d4f.a(this.e, bqfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
