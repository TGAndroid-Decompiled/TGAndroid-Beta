package defpackage;

import java.util.Arrays;
public final class lg7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof lg7)) {
            return false;
        }
        lg7 lg7Var = (lg7) obj;
        if (this.a != lg7Var.a || this.b != lg7Var.b || !Arrays.equals(this.c, lg7Var.c)) {
            return false;
        }
        return true;
    }
}
