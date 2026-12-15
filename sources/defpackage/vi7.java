package defpackage;

import java.util.Arrays;
public final class vi7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof vi7)) {
            return false;
        }
        vi7 vi7Var = (vi7) obj;
        if (this.a != vi7Var.a || this.b != vi7Var.b || !Arrays.equals(this.c, vi7Var.c)) {
            return false;
        }
        return true;
    }
}
