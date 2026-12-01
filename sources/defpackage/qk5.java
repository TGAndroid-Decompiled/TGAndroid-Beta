package defpackage;

import j$.util.Objects;
public final class qk5 {
    public final kq4 a;
    public final String b;
    public final String c;

    public qk5(kq4 kq4Var, String str, String str2) {
        jq4 a = kq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new kq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qk5) {
                qk5 qk5Var = (qk5) obj;
                if (this.a.equals(qk5Var.a) && Objects.equals(this.b, qk5Var.b) && Objects.equals(this.c, qk5Var.c)) {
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
