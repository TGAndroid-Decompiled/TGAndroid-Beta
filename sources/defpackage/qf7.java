package defpackage;

import java.util.Arrays;
public final class qf7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof qf7)) {
            return false;
        }
        qf7 qf7Var = (qf7) obj;
        if (this.a != qf7Var.a || this.b != qf7Var.b || !Arrays.equals(this.c, qf7Var.c)) {
            return false;
        }
        return true;
    }
}
