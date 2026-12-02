package defpackage;

import j$.util.Objects;
public final class uh0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public uh0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh0)) {
            return false;
        }
        uh0 uh0Var = (uh0) obj;
        if (this.c == uh0Var.c && this.d == uh0Var.d && Objects.equals(this.a, uh0Var.a) && Objects.equals(this.b, uh0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
