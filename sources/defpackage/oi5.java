package defpackage;

import j$.util.Objects;
public final class oi5 {
    public final ip4 a;
    public final String b;
    public final String c;

    public oi5(ip4 ip4Var, String str, String str2) {
        hp4 a = ip4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ip4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof oi5) {
                oi5 oi5Var = (oi5) obj;
                if (this.a.equals(oi5Var.a) && Objects.equals(this.b, oi5Var.b) && Objects.equals(this.c, oi5Var.c)) {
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
