package defpackage;

import j$.util.Objects;
public final class pj0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public pj0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj0)) {
            return false;
        }
        pj0 pj0Var = (pj0) obj;
        if (this.c == pj0Var.c && this.d == pj0Var.d && Objects.equals(this.a, pj0Var.a) && Objects.equals(this.b, pj0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
