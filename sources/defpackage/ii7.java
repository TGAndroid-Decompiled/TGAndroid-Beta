package defpackage;

import java.util.Arrays;
public final class ii7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof ii7)) {
            return false;
        }
        ii7 ii7Var = (ii7) obj;
        if (this.a != ii7Var.a || this.b != ii7Var.b || !Arrays.equals(this.c, ii7Var.c)) {
            return false;
        }
        return true;
    }
}
