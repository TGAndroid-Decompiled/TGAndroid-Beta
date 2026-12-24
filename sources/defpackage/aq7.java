package defpackage;

import java.util.Arrays;
public final class aq7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof aq7)) {
            return false;
        }
        aq7 aq7Var = (aq7) obj;
        if (this.a != aq7Var.a || this.b != aq7Var.b || !Arrays.equals(this.c, aq7Var.c)) {
            return false;
        }
        return true;
    }
}
