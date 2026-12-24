package defpackage;

import java.util.Arrays;
public final class ak7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof ak7)) {
            return false;
        }
        ak7 ak7Var = (ak7) obj;
        if (this.a != ak7Var.a || this.b != ak7Var.b || !Arrays.equals(this.c, ak7Var.c)) {
            return false;
        }
        return true;
    }
}
