package defpackage;

import java.util.Arrays;
public final class bh7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof bh7)) {
            return false;
        }
        bh7 bh7Var = (bh7) obj;
        if (this.a != bh7Var.a || this.b != bh7Var.b || !Arrays.equals(this.c, bh7Var.c)) {
            return false;
        }
        return true;
    }
}
