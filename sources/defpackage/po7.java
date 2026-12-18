package defpackage;

import java.util.Arrays;
public final class po7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof po7)) {
            return false;
        }
        po7 po7Var = (po7) obj;
        if (this.a != po7Var.a || this.b != po7Var.b || !Arrays.equals(this.c, po7Var.c)) {
            return false;
        }
        return true;
    }
}
