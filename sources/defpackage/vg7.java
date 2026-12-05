package defpackage;

import java.util.Arrays;
public final class vg7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof vg7)) {
            return false;
        }
        vg7 vg7Var = (vg7) obj;
        if (this.a != vg7Var.a || this.b != vg7Var.b || !Arrays.equals(this.c, vg7Var.c)) {
            return false;
        }
        return true;
    }
}
