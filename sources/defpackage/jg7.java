package defpackage;

import java.util.Arrays;
public final class jg7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof jg7)) {
            return false;
        }
        jg7 jg7Var = (jg7) obj;
        if (this.a != jg7Var.a || this.b != jg7Var.b || !Arrays.equals(this.c, jg7Var.c)) {
            return false;
        }
        return true;
    }
}
