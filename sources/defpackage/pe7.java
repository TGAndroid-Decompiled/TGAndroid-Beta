package defpackage;

import java.util.Arrays;
public final class pe7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof pe7)) {
            return false;
        }
        pe7 pe7Var = (pe7) obj;
        if (this.a != pe7Var.a || this.b != pe7Var.b || !Arrays.equals(this.c, pe7Var.c)) {
            return false;
        }
        return true;
    }
}
