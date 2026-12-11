package defpackage;

import java.util.Arrays;
public final class dl1 extends jr5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final jr5[] f;

    public dl1(String str, boolean z, boolean z2, String[] strArr, jr5[] jr5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = jr5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dl1.class == obj.getClass()) {
                dl1 dl1Var = (dl1) obj;
                if (this.c == dl1Var.c && this.d == dl1Var.d && this.b.equals(dl1Var.b) && Arrays.equals(this.e, dl1Var.e) && Arrays.equals(this.f, dl1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((527 + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31);
    }
}
