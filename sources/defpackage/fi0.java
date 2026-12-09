package defpackage;

import j$.util.Objects;
public final class fi0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public fi0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi0)) {
            return false;
        }
        fi0 fi0Var = (fi0) obj;
        if (this.c == fi0Var.c && this.d == fi0Var.d && Objects.equals(this.a, fi0Var.a) && Objects.equals(this.b, fi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
