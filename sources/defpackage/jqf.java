package defpackage;

import java.util.Arrays;
public final class jqf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public jqf(ao2 ao2Var) {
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
        if (!(obj instanceof jqf)) {
            return false;
        }
        jqf jqfVar = (jqf) obj;
        if (m4f.a(this.a, jqfVar.a) && m4f.a(this.b, jqfVar.b) && m4f.a(this.c, jqfVar.c) && m4f.a(this.d, jqfVar.d) && m4f.a(this.e, jqfVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
