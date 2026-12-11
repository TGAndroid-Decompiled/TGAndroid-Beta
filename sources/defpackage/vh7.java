package defpackage;

import java.util.Arrays;
public final class vh7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof vh7)) {
            return false;
        }
        vh7 vh7Var = (vh7) obj;
        if (this.a != vh7Var.a || this.b != vh7Var.b || !Arrays.equals(this.c, vh7Var.c)) {
            return false;
        }
        return true;
    }
}
