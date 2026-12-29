package defpackage;

import java.util.Arrays;
public final class kl1 extends ms5 {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final ms5[] f;

    public kl1(String str, boolean z, boolean z2, String[] strArr, ms5[] ms5VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = ms5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kl1.class == obj.getClass()) {
                kl1 kl1Var = (kl1) obj;
                if (this.c == kl1Var.c && this.d == kl1Var.d && this.b.equals(kl1Var.b) && Arrays.equals(this.e, kl1Var.e) && Arrays.equals(this.f, kl1Var.f)) {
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
