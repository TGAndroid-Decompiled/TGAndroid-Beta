package defpackage;

import java.util.Arrays;
public final class nd7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof nd7)) {
            return false;
        }
        nd7 nd7Var = (nd7) obj;
        if (this.a != nd7Var.a || this.b != nd7Var.b || !Arrays.equals(this.c, nd7Var.c)) {
            return false;
        }
        return true;
    }
}
