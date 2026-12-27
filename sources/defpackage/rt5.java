package defpackage;

import j$.util.Objects;
public final class rt5 {
    public final cx4 a;
    public final String b;
    public final String c;

    public rt5(cx4 cx4Var, String str, String str2) {
        bx4 a = cx4Var.a();
        a.a = null;
        a.l = null;
        this.a = new cx4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rt5) {
                rt5 rt5Var = (rt5) obj;
                if (this.a.equals(rt5Var.a) && Objects.equals(this.b, rt5Var.b) && Objects.equals(this.c, rt5Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
