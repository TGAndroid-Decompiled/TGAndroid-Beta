package defpackage;

import java.util.Arrays;
public final class rf7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof rf7)) {
            return false;
        }
        rf7 rf7Var = (rf7) obj;
        if (this.a != rf7Var.a || this.b != rf7Var.b || !Arrays.equals(this.c, rf7Var.c)) {
            return false;
        }
        return true;
    }
}
