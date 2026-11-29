package defpackage;

import java.util.Arrays;
public final class je7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof je7)) {
            return false;
        }
        je7 je7Var = (je7) obj;
        if (this.a != je7Var.a || this.b != je7Var.b || !Arrays.equals(this.c, je7Var.c)) {
            return false;
        }
        return true;
    }
}
