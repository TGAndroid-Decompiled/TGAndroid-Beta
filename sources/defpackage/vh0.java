package defpackage;

import j$.util.Objects;
public final class vh0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public vh0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh0)) {
            return false;
        }
        vh0 vh0Var = (vh0) obj;
        if (this.c == vh0Var.c && this.d == vh0Var.d && Objects.equals(this.a, vh0Var.a) && Objects.equals(this.b, vh0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
