package defpackage;

import java.util.Arrays;
public final class vp7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof vp7)) {
            return false;
        }
        vp7 vp7Var = (vp7) obj;
        if (this.a != vp7Var.a || this.b != vp7Var.b || !Arrays.equals(this.c, vp7Var.c)) {
            return false;
        }
        return true;
    }
}
