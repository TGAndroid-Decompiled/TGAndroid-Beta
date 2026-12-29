package defpackage;

import java.util.Arrays;
public final class iii {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public iii(vn2 vn2Var) {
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
        if (!(obj instanceof iii)) {
            return false;
        }
        iii iiiVar = (iii) obj;
        if (kxh.a(this.a, iiiVar.a) && kxh.a(this.b, iiiVar.b) && kxh.a(this.c, iiiVar.c) && kxh.a(this.d, iiiVar.d) && kxh.a(this.e, iiiVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
