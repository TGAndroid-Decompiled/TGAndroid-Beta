package defpackage;

import j$.util.Objects;
public final class ai0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public ai0(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai0)) {
            return false;
        }
        ai0 ai0Var = (ai0) obj;
        if (this.c == ai0Var.c && this.d == ai0Var.d && Objects.equals(this.a, ai0Var.a) && Objects.equals(this.b, ai0Var.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }
}
