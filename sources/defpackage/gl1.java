package defpackage;

import java.util.Arrays;
public final class gl1 extends gs5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final gs5[] f;

    public gl1(String str, boolean z, boolean z2, String[] strArr, gs5[] gs5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = gs5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && gl1.class == obj.getClass()) {
                gl1 gl1Var = (gl1) obj;
                if (this.c == gl1Var.c && this.d == gl1Var.d && this.b.equals(gl1Var.b) && Arrays.equals(this.e, gl1Var.e) && Arrays.equals(this.f, gl1Var.f)) {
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
