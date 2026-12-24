package defpackage;

import j$.util.Objects;
public final class sj0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public sj0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj0)) {
            return false;
        }
        sj0 sj0Var = (sj0) obj;
        if (this.c == sj0Var.c && this.d == sj0Var.d && Objects.equals(this.a, sj0Var.a) && Objects.equals(this.b, sj0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
