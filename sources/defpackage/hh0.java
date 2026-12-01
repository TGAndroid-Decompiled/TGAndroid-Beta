package defpackage;

import j$.util.Objects;
public final class hh0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public hh0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh0)) {
            return false;
        }
        hh0 hh0Var = (hh0) obj;
        if (this.c == hh0Var.c && this.d == hh0Var.d && Objects.equals(this.a, hh0Var.a) && Objects.equals(this.b, hh0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
