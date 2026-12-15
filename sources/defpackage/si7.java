package defpackage;

import java.util.Arrays;
public final class si7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof si7)) {
            return false;
        }
        si7 si7Var = (si7) obj;
        if (this.a != si7Var.a || this.b != si7Var.b || !Arrays.equals(this.c, si7Var.c)) {
            return false;
        }
        return true;
    }
}
