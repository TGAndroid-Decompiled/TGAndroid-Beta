package defpackage;

import j$.util.Objects;
public final class si0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public si0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si0)) {
            return false;
        }
        si0 si0Var = (si0) obj;
        if (this.c == si0Var.c && this.d == si0Var.d && Objects.equals(this.a, si0Var.a) && Objects.equals(this.b, si0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
