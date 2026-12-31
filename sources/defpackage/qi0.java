package defpackage;

import j$.util.Objects;
public final class qi0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public qi0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qi0)) {
            return false;
        }
        qi0 qi0Var = (qi0) obj;
        if (this.c == qi0Var.c && this.d == qi0Var.d && Objects.equals(this.a, qi0Var.a) && Objects.equals(this.b, qi0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
