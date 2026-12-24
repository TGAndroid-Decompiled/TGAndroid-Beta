package defpackage;

import j$.util.Objects;
public final class gi0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public gi0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi0)) {
            return false;
        }
        gi0 gi0Var = (gi0) obj;
        if (this.c == gi0Var.c && this.d == gi0Var.d && Objects.equals(this.a, gi0Var.a) && Objects.equals(this.b, gi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
