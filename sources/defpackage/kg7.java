package defpackage;

import java.util.Arrays;
public final class kg7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof kg7)) {
            return false;
        }
        kg7 kg7Var = (kg7) obj;
        if (this.a != kg7Var.a || this.b != kg7Var.b || !Arrays.equals(this.c, kg7Var.c)) {
            return false;
        }
        return true;
    }
}
