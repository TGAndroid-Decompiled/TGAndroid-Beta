package defpackage;

import java.util.Arrays;
public final class np7 {
    public long a;
    public long b;
    public byte[] c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof np7)) {
            return false;
        }
        np7 np7Var = (np7) obj;
        if (this.a != np7Var.a || this.b != np7Var.b || !Arrays.equals(this.c, np7Var.c)) {
            return false;
        }
        return true;
    }
}
